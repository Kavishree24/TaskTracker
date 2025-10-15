package com.task_tracker.repository;

import com.task_tracker.entity.TaskEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface TaskRepository extends MongoRepository<TaskEntity,String > {
}
