package com.example.melony.melonday.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.melony.melonday.dto.MelonDTO;
import com.example.melony.melonday.vo.MelonVO;

import java.util.List;

public interface MelonService {
    Page<MelonVO> getPage(Integer page,Integer size,Integer categoryId,String season,String keyword);
    MelonVO getDetail(Integer id);
    void save(MelonDTO dto);

    void update(Integer id, MelonDTO dto);

    void delete (Integer id);
    List<MelonVO> getRandomList(Integer count);
}
