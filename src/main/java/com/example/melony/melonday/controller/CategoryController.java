package com.example.melony.melonday.controller;
import com.example.melony.melonday.common.Result;
import com.example.melony.melonday.entity.Category;
import com.example.melony.melonday.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    /**
     * 获取所有分类列表
     * 用途：前端下拉框、分类导航
     */
    @GetMapping
    public Result<List<Category>> getAll() {
        return Result.success(categoryService.getAll());
    }

    /**
     * 根据ID获取单个分类
     */
    @GetMapping("/{id}")
    public Result<Category> getById(@PathVariable Integer id) {
        return Result.success(categoryService.getById(id));
    }
}