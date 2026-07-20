package com.example.melony.melonday.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.melony.melonday.entity.Category;
import com.example.melony.melonday.mapper.CategoryMapper;
import com.example.melony.melonday.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {
    private final CategoryMapper categoryMapper;
    @Override
    public List<Category> getAll(){
        LambdaQueryWrapper<Category> wrapper=new LambdaQueryWrapper<>();
        wrapper.orderByAsc(Category::getSortOrder);//按照排序字段升序
        return categoryMapper.selectList(wrapper);
    }
    @Override
    public Category getById(Integer id){
        return categoryMapper.selectById(id);
    }

}
