package com.example.demo.controller;

import com.example.demo.common.Result;
import com.example.demo.entity.User;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;
    @PostMapping("/login")
    public Result<Map<String, Object>> login(@RequestParam String username, @RequestParam String password){
        Map<String, Object> map = userService.login(username, password);
        if (map == null) {
            return Result.error("用户名或密码错误");
        }
        return Result.success(map);
    }
    @PostMapping("/register")
    public Result<String> register(@RequestParam String username, @RequestParam String password, @RequestParam String phone, @RequestParam String role){
        String msg = userService.register(username, password, phone, role);
        if ("注册成功".equals(msg)) {
            return Result.success(msg);
        }
        return Result.error(msg);
    }
    @GetMapping("/teacher")
    public Result<List<User>> listTeachers() {
        return Result.success(userService.listTeachers());
    }
}
