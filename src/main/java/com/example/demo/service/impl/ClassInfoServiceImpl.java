package com.example.demo.service.impl;

import com.example.demo.entity.ClassInfo;
import com.example.demo.mapper.ClassInfoMapper;
import com.example.demo.service.ClassInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClassInfoServiceImpl implements ClassInfoService {
    @Autowired
    private ClassInfoMapper classInfoMapper;
    @Override
    public void createClassInfo(ClassInfo classInfo){
        classInfoMapper.insert(classInfo);
    }
    @Override
    public List<ClassInfo> listAll(){
        return classInfoMapper.selectList(null);
    }
    @Override
    public void updateClassInfo(ClassInfo classInfo){classInfoMapper.updateById(classInfo);}
    @Override
    public void deleteClassInfo(Long id){
        classInfoMapper.deleteById(id);
    }
    @Override
    public ClassInfo getById(Long id) {
        return classInfoMapper.selectById(id);
    }
}
