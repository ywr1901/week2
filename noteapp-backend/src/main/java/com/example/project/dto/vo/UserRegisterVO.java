package com.example.project.dto.vo;

import lombok.Data;

/** 用户注册响应 */
@Data
public class UserRegisterVO {
    private Long userId;
    private String username;
    private String email;
    private String message;
}