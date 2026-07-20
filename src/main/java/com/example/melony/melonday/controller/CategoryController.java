package com.example.melony.melonday.controller;
import com.example.melony.melonday.common.Result;
import com.example.melony.melonday.entity.Category;
import com.example.melony.melonday.service.CategoryService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequestMapping("/api/categories")
@RequiredArgsConstructor
@RestController
public class CategoryController {
    private final CategoryService categoryService;
    @GetMapping
    public Result<List<Category>> getAll(){
        return Result.success(categoryService.getAll());
    }
}
