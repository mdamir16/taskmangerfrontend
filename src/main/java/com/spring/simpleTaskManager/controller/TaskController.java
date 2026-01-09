package com.spring.simpleTaskManager.controller;

import com.spring.simpleTaskManager.DTOLayer.TaskDto;
import com.spring.simpleTaskManager.Service.TaskService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    @PostMapping
    public TaskDto create(Authentication auth, @RequestBody TaskDto dto) {
        return service.createTask(auth.getName(), dto);
    }

    @GetMapping
    public List<TaskDto> get(Authentication auth,
                             @RequestParam(required = false) String status,
                             @RequestParam(required = false) String priority) {
        return service.getTasks(auth.getName(), status, priority);
    }

    @PutMapping("/{id}")
    public TaskDto update(Authentication auth, @PathVariable Integer id, @RequestBody TaskDto dto) {
        return service.updateTask(auth.getName(), id, dto);
    }

    @DeleteMapping("/{id}")
    public String delete(Authentication auth, @PathVariable Integer id) {
        service.deleteTask(auth.getName(), id);
        return "Deleted";
    }
}