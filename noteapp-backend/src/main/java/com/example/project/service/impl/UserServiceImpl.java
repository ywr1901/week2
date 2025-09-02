package com.example.project.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.project.common.ex.BusinessException;
import com.example.project.dto.form.UserRegisterForm;
import com.example.project.dto.vo.UserLoginVO;
import com.example.project.dto.vo.UserRegisterVO;
import com.example.project.entity.User;
import com.example.project.mapper.UserMapper;
import com.example.project.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.example.project.dto.form.UserLoginForm;

import java.time.LocalDateTime;


@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserMapper userMapper;

    @Override
    public UserLoginVO login(UserLoginForm form) {
        // 1. 根据用户名查询用户
        User user = userMapper.selectOne(new LambdaQueryWrapper<User>()
                .eq(User::getUsername, form.getUsername()));

        // 2. 用户不存在或密码错误
        if (user == null || !form.getPassword().equals(user.getPassword())) {
            throw new BusinessException("用户名或密码错误");
        }

        // 4. 返回登录结果
        UserLoginVO vo = new UserLoginVO();
        vo.setUserId(user.getId());
        vo.setUsername(user.getUsername());
        return vo;
    }

    @Override
    public UserRegisterVO register(UserRegisterForm form) {
        // 1. 检查用户名是否已存在
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getUsername, form.getUsername());
        User existingUser = userMapper.selectOne(queryWrapper);

        if (existingUser != null) {
            throw new BusinessException("用户名已存在");
        }

        // 2. 检查邮箱是否已存在
        LambdaQueryWrapper<User> emailQueryWrapper = new LambdaQueryWrapper<>();
        emailQueryWrapper.eq(User::getEmail, form.getEmail());
        User existingEmailUser = userMapper.selectOne(emailQueryWrapper);

        if (existingEmailUser != null) {
            throw new BusinessException("邮箱已被注册");
        }

        // 3. 创建新用户
        User newUser = new User();
        newUser.setUsername(form.getUsername());
        newUser.setPassword(form.getPassword()); // 实际项目中应该加密密码
        newUser.setEmail(form.getEmail());
        newUser.setCreateTime(LocalDateTime.now());
        newUser.setUpdateTime(LocalDateTime.now());

        // 4. 保存到数据库
        int result = userMapper.insert(newUser);
        if (result <= 0) {
            throw new BusinessException("注册失败，请重试");
        }

        // 5. 构造返回结果
        UserRegisterVO vo = new UserRegisterVO();
        vo.setUserId(newUser.getId());
        vo.setUsername(newUser.getUsername());
        vo.setEmail(newUser.getEmail());
        vo.setMessage("注册成功");

        return vo;
    }
}
