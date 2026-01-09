package com.spring.simpleTaskManager.mapper;

import com.spring.simpleTaskManager.DTOLayer.CategoryDto;
import com.spring.simpleTaskManager.Entity.Category;

public class CategoryMapper {
    public static CategoryDto toDto(Category c) {
        CategoryDto dto = new CategoryDto();
        dto.setId(c.getId());
        dto.setName(c.getName());
        return dto;
    }

    public static Category toEntity(CategoryDto dto) {
        Category c = new Category();
        c.setId(dto.getId());
        c.setName(dto.getName());
        return c;
    }

}
