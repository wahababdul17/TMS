package com.example.TMS.controller;

import com.example.TMS.dto.RequestDTO;
import com.example.TMS.dto.ResponceDTO;
import com.example.TMS.entity.Task;
import com.example.TMS.exception.InputNotMatch;
import com.example.TMS.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {


    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping("/get")
    public ResponseEntity<List<Task>> getTasks(ResponceDTO responceDTO) {
        return new ResponseEntity<>(taskService.findTasks(responceDTO), HttpStatus.OK);
    }

    @PostMapping("/create")
    public ResponseEntity<ResponceDTO> createTask(@Valid @RequestBody RequestDTO requestDTO) throws InputNotMatch {
        return ResponseEntity.status(HttpStatus.CREATED).body(taskService.create(requestDTO));
    }

    @PatchMapping("/update/{id}")
    public ResponseEntity<ResponceDTO> updateTask(@PathVariable Long id, @Valid @RequestBody RequestDTO requestDTO) {
        return taskService.update(id, requestDTO);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void>deleteTask(@PathVariable Long id){
        return taskService.delete(id);
    }

}
