package com.example.notificationservice.kafka.event;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TaskEvent {

    private Long taskId;
    private String title;
    private String description;
    private boolean done;

    private Long categoryId;
    private String categoryName;

    private Long userId;
    private String userName;

    private TaskEventType taskEventType;
    private Instant createdAt;
}