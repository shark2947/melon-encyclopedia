package com.example.melony.melonday.mapper;

import org.apache.ibatis.annotations.Mapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.melony.melonday.entity.Melon;

@Mapper
public interface MelonMapper extends BaseMapper<Melon> {
}
