package com.spring.simpleTaskManager.controller;

import com.spring.simpleTaskManager.DTOLayer.CategoryDto;
import com.spring.simpleTaskManager.Service.CategoryService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final CategoryService service;
    public CategoryController(CategoryService service){this.service=service;}

    @PostMapping
    public CategoryDto create(Authentication auth, @RequestBody CategoryDto dto){
        return service.createCategory(auth.getName(),dto);
    }

    @GetMapping
    public List<CategoryDto> get(Authentication auth){
        return service.getCategories(auth.getName());
    }

    @DeleteMapping("/{id}")
    public String delete(Authentication auth,@PathVariable Integer id){
        service.deleteCategory(auth.getName(),id);
        return "Deleted";
    }
}
