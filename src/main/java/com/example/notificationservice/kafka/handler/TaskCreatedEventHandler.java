package com.example.notificationservice.kafka.handler;

import com.example.notificationservice.kafka.event.TaskEvent;
import com.example.notificationservice.kafka.event.TaskEventType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class TaskCreatedEventHandler implements TaskEventHandler {

    private static final Logger log = LoggerFactory.getLogger(TaskCreatedEventHandler.class);

    @Override
    public TaskEventType getSupportedType() {
        return TaskEventType.TASK_CREATED;
    }

    @Override
    public void handle(TaskEvent event) {
        log.info("Уведомление: создана задача '{}' для пользователя '{}'",
                event.getTitle(),
                event.getUserName());
    }
}