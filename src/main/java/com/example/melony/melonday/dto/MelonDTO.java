package com.example.melony.melonday.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class MelonDTO {
    private Integer id;
    @NotBlank(message = "名称不能为空")
    private String name;
    private String scientificName; // 拉丁学名
    @NotNull(message = "分类不能为空")
    private Integer categoryId;// 分类ID
    private String origin;// 产地
    private String season;// 季节
    private Integer sweetness;// 甜度
    private Double waterContent;// 含水量
    private String description;// 详细介绍
    private String nutrition;// 营养成分
    private String tips;// 食用/挑选推荐
    private String coverImage;// 封面首页图
    private String images;// 多图列表
}
