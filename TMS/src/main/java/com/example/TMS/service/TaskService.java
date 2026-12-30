package com.example.TMS.service;

import com.example.TMS.dto.RequestDTO;
import com.example.TMS.dto.ResponceDTO;
import com.example.TMS.entity.Task;
import com.example.TMS.exception.IdNotfoundException;
import com.example.TMS.exception.InputNotMatch;
import com.example.TMS.repository.TaskRepo;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
@Service
public class TaskService {

    private final TaskRepo taskRepo;

    public TaskService(TaskRepo taskRepo) {
        this.taskRepo = taskRepo;
    }

    public List<Task> findTasks(ResponceDTO responceDTO) {
        return taskRepo.findAll();
    }


    public ResponceDTO create(@Valid RequestDTO requestDTO) throws InputNotMatch {

        if(requestDTO.getTitle()==null||requestDTO.getPriority()==null){
            throw new InputNotMatch("Title and Priority cannot be null");
        }
        Task task=new Task();
        task.setTitle(requestDTO.getTitle());
        task.setDescription(requestDTO.getDescription());
        task.setPriority(requestDTO.getPriority());
        task.setCreatedAt(LocalDateTime.now());
        Task savedTask=taskRepo.save(task);

        return maptoResponseDTO(savedTask);
    }

    private ResponceDTO maptoResponseDTO(Task savedTask) {
        return new ResponceDTO(savedTask.getId(), savedTask.getTitle(), savedTask.getDescription(), savedTask.getPriority());
    }


    public ResponseEntity<ResponceDTO> update(Long id, @Valid RequestDTO requestDTO) throws IdNotfoundException {
        if(id==null||id<=0){
            throw new IdNotfoundException("Invalid ID");
        }
        Task task=taskRepo.findById(id).orElse(null);
        if(task==null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        task.setCompletedAt(true);
        Task updatedTask=taskRepo.save(task);
        return new ResponseEntity<>(maptoResponseDTO(updatedTask), HttpStatus.OK);
    }


    public ResponseEntity<Void> delete(Long id) {
        if(id==null||id<=0){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        taskRepo.deleteById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
