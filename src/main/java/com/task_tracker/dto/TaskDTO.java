package com.task_tracker.dto;

import com.task_tracker.enums.TaskTracker;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TaskDTO {
    private String id;
    private String description;
    private TaskTracker status;
    private String createdAt;
    private String updatedAt;

}
