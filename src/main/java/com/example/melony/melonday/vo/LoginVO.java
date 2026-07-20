package com.example.melony.melonday.vo;

import lombok.Data;

@Data
public class LoginVO {
    private String token;
    private String nickname; //用户昵称，用于页面显示
    private String role; //用户角色，用于权限控制
    private String avatar; //用户头像，用于页面显示
}
