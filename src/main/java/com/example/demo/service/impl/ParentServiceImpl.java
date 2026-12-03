package com.example.demo.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.demo.entity.ClassInfo;
import com.example.demo.entity.Student;
import com.example.demo.mapper.ClassInfoMapper;
import com.example.demo.mapper.StudentMapper;
import com.example.demo.service.ParentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ParentServiceImpl implements ParentService {
    @Autowired
    private StudentMapper studentMapper;
    @Autowired
    private ClassInfoMapper classInfoMapper;

    @Override
    public List<ClassInfo> getMySchedule(Long parentId) {
        // ① 查我的孩子
        QueryWrapper<Student> wrapper = new QueryWrapper<>();
        wrapper.eq("parent_id", parentId);
        List<Student> students = studentMapper.selectList(wrapper);

        // ② 收集孩子的班级id(跳过还没分班的)
        List<Long> classIds = new ArrayList<>();
        for (Student s : students) {
            if (s.getClassId() != null) {
                classIds.add(s.getClassId());
            }
        }

        // ③ 还没分班,返回空
        if (classIds.isEmpty()) {
            return new ArrayList<>();
        }

        // ④ 查这些班级的课程表
        QueryWrapper<ClassInfo> classWrapper = new QueryWrapper<>();
        classWrapper.in("id", classIds);
        return classInfoMapper.selectList(classWrapper);
    }
}
