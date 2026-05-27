package com.example.notificationservice.kafka.handler;

import com.example.notificationservice.kafka.event.TaskEvent;
import com.example.notificationservice.kafka.event.TaskEventType;

public interface TaskEventHandler {

    TaskEventType getSupportedType();

    void handle(TaskEvent event);
}