package com.example.demo.service;

import com.example.demo.entity.ClassInfo;

import java.util.List;

public interface ClassInfoService {
    void createClassInfo(ClassInfo classInfo);
    List<ClassInfo> listAll();
    void deleteClassInfo(Long id);
    void updateClassInfo(ClassInfo classInfo);
    ClassInfo getById(Long id);
}
