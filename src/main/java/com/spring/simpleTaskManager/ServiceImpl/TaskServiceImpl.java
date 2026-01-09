package com.spring.simpleTaskManager.ServiceImpl;

import java.util.List;
import java.util.stream.Collectors;

import com.spring.simpleTaskManager.DTOLayer.TaskDto;
import com.spring.simpleTaskManager.ExceptionHandler.ResourceNotFoundException;
import com.spring.simpleTaskManager.ExceptionHandler.UnauthorizedAccessException;
import com.spring.simpleTaskManager.mapper.TaskMapper;
import org.springframework.stereotype.Service;


import com.spring.simpleTaskManager.Entity.Task;
import com.spring.simpleTaskManager.Repository.TaskRepository;

import com.spring.simpleTaskManager.Service.TaskService;

import static com.spring.simpleTaskManager.mapper.TaskMapper.toDto;
import static com.spring.simpleTaskManager.mapper.TaskMapper.toEntity;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository repo;

    public TaskServiceImpl(TaskRepository repo) {
        this.repo = repo;
    }

    @Override
    public TaskDto createTask(String u, TaskDto d) {
        Task t = toEntity(d);
        t.setUserId(u);
        if (t.getStatus() == null) t.setStatus("PENDING");
        return toDto(repo.save(t));
    }


    @Override
    public List<TaskDto> getTasks(String u, String s, String p) {
        List<Task> tasks = (s != null && p != null) ?
                repo.findByUserIdAndStatusAndPriority(u, s, p) :
                repo.findByUserId(u);

        return tasks.stream().map(TaskMapper::toDto).toList();
    }

    @Override
    public TaskDto updateTask(String u, Integer id, TaskDto d) {
        Task t = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Task not found"));
        if (!t.getUserId().equals(u)) throw new UnauthorizedAccessException("Not permitted");

        t.setTitle(d.getTitle());
        t.setDescription(d.getDescription());
        t.setStatus(d.getStatus());
        t.setPriority(d.getPriority());
        t.setCategoryId(d.getCategoryId());
        t.setDueDate(d.getDueDate());

        return toDto(repo.save(t));
    }

    @Override
    public void deleteTask(String u, Integer id) {
        Task t = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Task not found"));
        if (!t.getUserId().equals(u)) throw new UnauthorizedAccessException("No delete permission");
        repo.delete(t);
    }
}