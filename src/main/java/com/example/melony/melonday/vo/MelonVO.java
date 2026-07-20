package com.example.melony.melonday.vo;
import lombok.Data;
import java.util.List;
import java.util.Map;
@Data
public class MelonVO {

    private Integer id;                 // 瓜类ID
    private String name;                // 名称
    private String scientificName;      // 拉丁学名
    private String categoryName;        // 分类名称（关联查询展示用）
    private String origin;              // 产地
    private String season;              // 季节
    private Integer sweetness;          // 甜度 1-5
    private Double waterContent;        // 含水量
    private String description;         // 详细描述
    private Map<String, Object> nutrition;  // 营养成分（从JSON解析）
    private String tips;                // 食用/挑选建议
    private String coverImage;          // 封面图
    private List<String> images;        // 多图列表（从JSON解析）
    private Integer viewCount;          // 浏览次数
}