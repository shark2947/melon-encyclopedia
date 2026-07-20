package com.example.melony.melonday.service;

import com.example.melony.melonday.entity.Category;

import java.util.List;

public interface CategoryService {
    List<Category> getAll();//查询所有分类
    Category getById(Integer id);//根据Id获取分类，返回分类对象
}
