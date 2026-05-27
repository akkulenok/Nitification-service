package com.example.notificationservice.service;

import com.example.notificationservice.kafka.event.TaskEvent;
import com.example.notificationservice.kafka.event.TaskEventType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    private static final Logger log = LoggerFactory.getLogger(NotificationService.class);

    public void processTaskEvent(TaskEvent event) {
        if (event.getTaskEventType() == TaskEventType.TASK_CREATED) {
            log.info("Уведомление: создана задача '{}' для пользователя '{}'",
                    event.getTitle(),
                    event.getUserName());
            return;
        }

        if (event.getTaskEventType() == TaskEventType.TASK_UPDATED) {
            log.info("Уведомление: задача '{}' обновлена", event.getTitle());
            return;
        }

        if (event.getTaskEventType() == TaskEventType.TASK_DELETED) {
            log.info("Уведомление: задача '{}' удалена", event.getTitle());
            return;
        }

        log.warn("Получен неизвестный тип события: {}", event.getTaskEventType());
    }
}