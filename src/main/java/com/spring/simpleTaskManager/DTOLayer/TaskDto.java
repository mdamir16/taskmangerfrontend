package com.spring.simpleTaskManager.DTOLayer;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TaskDto  {
    private Integer id;
    private String title;
    private String description;
    private LocalDate dueDate;
    private String priority;
    private String status;
    private String categoryId;
}
