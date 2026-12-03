package com.example.demo.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.demo.entity.User;
import com.example.demo.mapper.UserMapper;
import com.example.demo.service.UserService;
import com.example.demo.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    UserMapper userMapper;
    @Override
    public Map<String, Object> login(String username, String password) {
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.eq("username", username);
        User user = userMapper.selectOne(wrapper);
        if (user == null) {
            return null;
        }
        if (!user.getPassword().equals(password)) {
            return null;
        }
        // —— 验证通过,下面全是"登录成功"的业务 ——
        String token = JwtUtil.generateToken(user.getId(), user.getRole());   // 发 token
        Map<String, Object> map = new HashMap<>();
        map.put("token", token);
        map.put("id", user.getId());
        map.put("username", user.getUsername());
        map.put("name", user.getName());
        map.put("role", user.getRole());
        return map;   // 一次性返回 token + 用户信息
    }
    @Override
    public String register(String username, String password, String phone, String role){
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.eq("username", username);
        User exist = userMapper.selectOne(wrapper);
        if (exist != null) {
            return "用户名已存在";
        }
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setPhone(phone);
        user.setRole(role);
        userMapper.insert(user);
        return "注册成功";
    }
    @Override
    public List<User> listTeachers() {
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.eq("role", "teacher");           // 只查老师
        List<User> teachers = userMapper.selectList(wrapper);
        for (User t : teachers) {
            t.setPassword(null);                 // 不把密码返回给前端
        }
        return teachers;
    }
    @Override
    public boolean isTeacher(Long userId) {
        User user = userMapper.selectById(userId);
        return (user != null && user.getRole().equals("teacher"));
    }
    @Override
    public boolean isParent(Long userId) {
        User user = userMapper.selectById(userId);
        return (user != null && user.getRole().equals("parent"));
    }
}
