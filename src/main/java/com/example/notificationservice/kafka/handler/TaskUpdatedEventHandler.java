package com.example.notificationservice.kafka.handler;

import com.example.notificationservice.kafka.event.TaskEvent;
import com.example.notificationservice.kafka.event.TaskEventType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class TaskUpdatedEventHandler implements TaskEventHandler {

    private static final Logger log = LoggerFactory.getLogger(TaskUpdatedEventHandler.class);

    @Override
    public TaskEventType getSupportedType() {
        return TaskEventType.TASK_UPDATED;
    }

    @Override
    public void handle(TaskEvent event) {
        log.info("Уведомление: задача '{}' обновлена. Пользователь: '{}'",
                event.getTitle(),
                event.getUserName());
    }
}