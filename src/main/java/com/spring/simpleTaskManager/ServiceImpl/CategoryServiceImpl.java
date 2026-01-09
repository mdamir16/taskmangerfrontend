package com.spring.simpleTaskManager.ServiceImpl;
import com.spring.simpleTaskManager.DTOLayer.CategoryDto;
import com.spring.simpleTaskManager.Entity.Category;
import com.spring.simpleTaskManager.ExceptionHandler.ResourceNotFoundException;
import com.spring.simpleTaskManager.ExceptionHandler.UnauthorizedAccessException;
import com.spring.simpleTaskManager.Repository.CategoryRepository;
import com.spring.simpleTaskManager.Service.CategoryService;
import com.spring.simpleTaskManager.mapper.CategoryMapper;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.spring.simpleTaskManager.mapper.CategoryMapper .*;

    @Service
    public class CategoryServiceImpl implements CategoryService {

        private final CategoryRepository repo;

        public CategoryServiceImpl(CategoryRepository repo) {
            this.repo = repo;
        }

        @Override
        public CategoryDto createCategory(String u, CategoryDto d) {
            Category c = toEntity(d);
            c.setUserId(u);
            return toDto(repo.save(c));
        }

        @Override
        public List<CategoryDto> getCategories(String u) {
            return repo.findByUserId(u).stream()
                    .map(CategoryMapper::toDto)
                    .toList();
        }

        @Override
        public void deleteCategory(String u, Integer id) {
            Category c = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Category not found"));
            if (!c.getUserId().equals(u)) throw new UnauthorizedAccessException("Not permitted");
            repo.delete(c);
        }
    }


