package com.example.notificationservice.kafka.handler;

import com.example.notificationservice.kafka.event.TaskEvent;
import com.example.notificationservice.kafka.event.TaskEventType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class TaskDeletedEventHandler implements TaskEventHandler {

    private static final Logger log = LoggerFactory.getLogger(TaskDeletedEventHandler.class);

    @Override
    public TaskEventType getSupportedType() {
        return TaskEventType.TASK_DELETED;
    }

    @Override
    public void handle(TaskEvent event) {
        log.info("Уведомление: задача '{}' удалена. Пользователь: '{}'",
                event.getTitle(),
                event.getUserName());
    }
}