package com.task_tracker.service;

import com.task_tracker.dto.TaskDTO;
import com.task_tracker.entity.TaskEntity;
import com.task_tracker.enums.TaskTracker;
import com.task_tracker.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {
    private final TaskRepository taskRepository;

    public TaskDTO addTask(TaskDTO taskDTO){
        TaskEntity taskEntity = TaskEntity.builder()
                .id(taskDTO.getId())
                .description(taskDTO.getDescription())
                .status(taskDTO.getStatus())
//                .createdAt(taskDTO.getCreatedAt())
//                .updatedAt(taskDTO.getUpdatedAt())
                .build();

        taskRepository.save(taskEntity);
        return TaskDTO.builder()
                .id(taskEntity.getId())
                .description(taskEntity.getDescription())
                .status(taskEntity.getStatus())
                .createdAt(taskEntity.getCreatedAt())
                .updatedAt(taskEntity.getUpdatedAt())
                .build();

    }

    public TaskDTO updateTask(String id, TaskDTO taskDTO){
        TaskEntity taskEntity = taskRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"id not found"));
        taskEntity.setDescription(taskDTO.getDescription());
        taskEntity.setStatus(taskDTO.getStatus());
//        taskEntity.setCreatedAt(taskDTO.getCreatedAt());
//        taskEntity.setUpdatedAt(taskDTO.getUpdatedAt());
        taskRepository.save(taskEntity);
        return TaskDTO.builder()
                .id(taskEntity.getId())
                .description(taskEntity.getDescription())
                .status(taskEntity.getStatus())
                .createdAt(taskEntity.getCreatedAt())
                .updatedAt(taskEntity.getUpdatedAt())
                .build();
    }

    public String deleteTask(String id){
        TaskEntity taskEntity = taskRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"id not found"));
        taskRepository.delete(taskEntity);
        return  "deleted successfully";

    }

    public TaskDTO updateTaskStatus(String id , TaskDTO taskDTO){
        TaskEntity taskEntity = taskRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"id not found"));
        taskEntity.setStatus(taskDTO.getStatus());
//        taskEntity.setUpdatedAt(taskDTO.getUpdatedAt());
        taskRepository.save(taskEntity);
        return TaskDTO.builder()
                .id(taskEntity.getId())
                .description(taskEntity.getDescription())
                .status(taskEntity.getStatus())
                .createdAt(taskEntity.getCreatedAt())
                .updatedAt(taskEntity.getUpdatedAt())
                .build();
    }

    public List<TaskDTO> listAllTasks(){
       List<TaskEntity> taskEntityList = taskRepository.findAll();
       List<TaskDTO> taskDTOList = new ArrayList<>();
       for(TaskEntity taskEntity : taskEntityList){
            TaskDTO taskDTO = TaskDTO.builder()
                    .id(taskEntity.getId())
                    .description(taskEntity.getDescription())
                    .status(taskEntity.getStatus())
                    .createdAt(taskEntity.getCreatedAt())
                    .updatedAt(taskEntity.getUpdatedAt())
                    .build();
            taskDTOList.add(taskDTO);
       }
       return taskDTOList;
    }

    public List<TaskDTO> doneTaskList(){
        List<TaskEntity> taskEntityList = taskRepository.findAll();
        List<TaskDTO> taskDTOList = new ArrayList<>();
        for(TaskEntity taskEntity : taskEntityList){
            if(taskEntity.getStatus() == TaskTracker.DONE) {
                TaskDTO taskDTO = TaskDTO.builder()
                        .id(taskEntity.getId())
                        .description(taskEntity.getDescription())
                        .status(taskEntity.getStatus())
                        .createdAt(taskEntity.getCreatedAt())
                        .updatedAt(taskEntity.getUpdatedAt())
                        .build();
                taskDTOList.add(taskDTO);
            }
        }
        return taskDTOList;
    }

    public  List<TaskDTO> toDoTaskList(){
        List<TaskEntity> taskEntityList = taskRepository.findAll();
        List<TaskDTO> taskDTOList = new ArrayList<>();
        for (TaskEntity taskEntity : taskEntityList){
            if (taskEntity.getStatus() == TaskTracker.TODO){
                TaskDTO taskDTO = TaskDTO.builder()
                        .id(taskEntity.getId())
                        .description(taskEntity.getDescription())
                        .status(taskEntity.getStatus())
                        .createdAt(taskEntity.getCreatedAt())
                        .updatedAt(taskEntity.getUpdatedAt())
                        .build();
                taskDTOList.add(taskDTO);
            }
        }
        return taskDTOList;
    }

    public  List<TaskDTO> inProgressTaskList(){
        List<TaskEntity> taskEntityList = taskRepository.findAll();
        List<TaskDTO> taskDTOList = new ArrayList<>();
        for (TaskEntity taskEntity : taskEntityList){
            if (taskEntity.getStatus() == TaskTracker.IN_PROGRESS){
                TaskDTO taskDTO = TaskDTO.builder()
                        .id(taskEntity.getId())
                        .description(taskEntity.getDescription())
                        .status(taskEntity.getStatus())
                        .createdAt(taskEntity.getCreatedAt())
                        .updatedAt(taskEntity.getUpdatedAt())
                        .build();
                taskDTOList.add(taskDTO);
            }
        }
        return taskDTOList;
    }

}
