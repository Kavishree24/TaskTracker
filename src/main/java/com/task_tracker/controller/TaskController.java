package com.task_tracker.controller;


import com.task_tracker.dto.TaskDTO;
import com.task_tracker.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/taskTracker")
public class TaskController {

    private final TaskService taskService;

    @PostMapping("/add")
    public ResponseEntity<TaskDTO> addTask(@RequestBody TaskDTO taskDTO){
        return ResponseEntity.status(HttpStatus.CREATED).body(taskService.addTask(taskDTO));

    }
    @PutMapping("/updateTask/{id}")
    public ResponseEntity<TaskDTO> updateTask(@PathVariable  String id, @RequestBody TaskDTO taskDTO){
        return ResponseEntity.ok(taskService.updateTask(id, taskDTO));
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteTask(@PathVariable String id){
        return ResponseEntity.ok(taskService.deleteTask(id));
    }
    @PutMapping("/updateStatus/{id}")
    public ResponseEntity<TaskDTO> updateTaskStatus(@PathVariable String id, @RequestBody TaskDTO taskDTO){
        return ResponseEntity.ok(taskService.updateTaskStatus(id,taskDTO));
    }
    @GetMapping("/allTasks")
    public ResponseEntity<List<TaskDTO>> getAllTasks(){
        return  ResponseEntity.ok(taskService.listAllTasks());
    }
    @GetMapping("/getAllDoneTasks")
    public ResponseEntity<List<TaskDTO>> getAllDoneTasks(){
        return ResponseEntity.ok(taskService.doneTaskList());
    }
    @GetMapping("/getAllInProgressTasks")
    public ResponseEntity<List<TaskDTO>> getAllInProgressTasks(){
        return ResponseEntity.ok(taskService.inProgressTaskList());
    }
    @GetMapping("/getAllToDoTasks")
    public ResponseEntity<List<TaskDTO>> getAllToDoTasks(){
        return ResponseEntity.ok(taskService.toDoTaskList());
    }



}
