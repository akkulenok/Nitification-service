package com.example.notificationservice.kafka.consumer;

import com.example.notificationservice.kafka.event.TaskEvent;
import com.example.notificationservice.kafka.handler.TaskEventHandlerDispatcher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class TaskEventConsumer {

    private static final Logger log = LoggerFactory.getLogger(TaskEventConsumer.class);

    private final TaskEventHandlerDispatcher dispatcher;

    public TaskEventConsumer(TaskEventHandlerDispatcher dispatcher) {
        this.dispatcher = dispatcher;
    }

    @KafkaListener(
            topics = "${app.kafka.topic.task-events}",
            groupId = "${spring.kafka.consumer.group-id}"
    )
    public void consume(TaskEvent event) {
        log.info("Получено Kafka-событие: taskId={}, eventType={}",
                event.getTaskId(),
                event.getTaskEventType());

        dispatcher.dispatch(event);
    }
}