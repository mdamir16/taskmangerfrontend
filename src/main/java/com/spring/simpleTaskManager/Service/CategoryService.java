package com.spring.simpleTaskManager.Service;

import java.util.List;
import com.spring.simpleTaskManager.DTOLayer.CategoryDto;


public interface CategoryService {
    CategoryDto createCategory(String userId, CategoryDto dto);
    List<CategoryDto> getCategories(String userId);
    void deleteCategory(String userId,Integer id);
}
