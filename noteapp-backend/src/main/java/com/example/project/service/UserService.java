package com.example.project.service;

import com.example.project.dto.form.UserLoginForm;
import com.example.project.dto.form.UserRegisterForm;
import com.example.project.dto.vo.UserLoginVO;
import com.example.project.dto.vo.UserRegisterVO;

public interface UserService {
    UserLoginVO login(UserLoginForm form);
    UserRegisterVO register(UserRegisterForm form);  // 新增注册方法
}
