package com.example.demo.service;

import com.example.demo.entity.User;
import java.util.List;
import java.util.Map;

public interface UserService {
    Map<String, Object> login(String username, String password);
    String register(String username, String password, String phone, String role);
    List<User> listTeachers();
    boolean isTeacher(Long userId);
    boolean isParent(Long userId);
}
