package com.spring.simpleTaskManager.Service;

import java.util.List;


import com.spring.simpleTaskManager.DTOLayer.TaskDto;


public interface TaskService {
    TaskDto createTask(String userId, TaskDto dto);
    List<TaskDto> getTasks(String userId,String status,String priority);
    TaskDto updateTask(String userId,Integer id,TaskDto dto);
    void deleteTask(String userId,Integer id);
}
