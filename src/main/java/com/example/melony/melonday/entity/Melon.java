package com.example.melony.melonday.entity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 瓜类实体类，对应数据库 melon 表
 */
@Data
@TableName("melon")
public class Melon {

    /** 瓜类ID（主键自增） */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /** 名称 */
    private String name;

    /** 拉丁学名 */
    private String scientificName;

    /** 分类ID */
    private Integer categoryId;

    /** 产地（多个用英文分号隔开） */
    private String origin;

    /** 季节（春/夏/秋/冬） */
    private String season;

    /** 甜度（1~5） */
    private Integer sweetness;

    /** 含水量（百分比） */
    private Double waterContent;

    /** 详细介绍 */
    private String description;

    /** 营养成分（JSON格式） */
    private String nutrition;

    /** 食用/挑选推荐 */
    private String tips;

    /** 封面首页图 */
    private String coverImage;

    /** 多图列表（JSON数组） */
    private String images;

    /** 浏览量 */
    private Integer viewCount;

    /** 创建时间 */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /** 更新时间 */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}