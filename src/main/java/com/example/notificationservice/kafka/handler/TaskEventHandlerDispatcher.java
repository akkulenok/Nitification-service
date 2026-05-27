package com.example.notificationservice.kafka.handler;

import com.example.notificationservice.kafka.event.TaskEvent;
import com.example.notificationservice.kafka.event.TaskEventType;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class TaskEventHandlerDispatcher {

    private final Map<TaskEventType, TaskEventHandler> handlers;

    public TaskEventHandlerDispatcher(List<TaskEventHandler> handlerList) {
        this.handlers = handlerList.stream()
                .collect(Collectors.toMap(
                        TaskEventHandler::getSupportedType,
                        Function.identity()
                ));
    }

    public void dispatch(TaskEvent event) {
        TaskEventHandler handler = handlers.get(event.getTaskEventType());

        if (handler == null) {
            throw new RuntimeException("Нет обработчика для события: " + event.getTaskEventType());
        }

        handler.handle(event);
    }
}
