package com.spring.simpleTaskManager.mapper;

import com.spring.simpleTaskManager.DTOLayer.TaskDto;
import com.spring.simpleTaskManager.Entity.Task;

public class TaskMapper {

    public static TaskDto toDto(Task t) {
        TaskDto dto = new TaskDto();
        dto.setId(t.getId());
        dto.setTitle(t.getTitle());
        dto.setDescription(t.getDescription());
        dto.setDueDate(t.getDueDate());
        dto.setPriority(t.getPriority());
        dto.setStatus(t.getStatus());
        dto.setCategoryId(t.getCategoryId());
        return dto;
    }

    public static Task toEntity(TaskDto d) {
        Task t = new Task();
        t.setId(d.getId());
        t.setTitle(d.getTitle());
        t.setDescription(d.getDescription());
        t.setPriority(d.getPriority());
        t.setStatus(d.getStatus());
        t.setCategoryId(d.getCategoryId());
        t.setDueDate(d.getDueDate());
        return t;
    }
}
