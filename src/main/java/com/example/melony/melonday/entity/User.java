package com.example.melony.melonday.entity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("user")
public class User {
    @TableId(type = IdType.AUTO)
    private Integer id;//用户ID
    private String username;//用户名
    private String password;//密码
    private String nickname;//昵称
    private String avatar;//头像
    private String role;//角色
    private Integer status;//状态

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;//创建时间

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;//更新时间
}