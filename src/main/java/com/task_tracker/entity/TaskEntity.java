package com.task_tracker.entity;

import com.task_tracker.enums.TaskTracker;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(value = "Task tracker")
public class TaskEntity {
    @Id
    private String id;
    private String description;
    private TaskTracker status;
    private String createdAt;
    private String updatedAt;
}
