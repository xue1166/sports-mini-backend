package com.example.demo.service;

import com.example.demo.entity.ClassInfo;

import java.util.List;

public interface ParentService {
    List<ClassInfo> getMySchedule(Long parentId);   // 查看孩子所在班级的课程表
}