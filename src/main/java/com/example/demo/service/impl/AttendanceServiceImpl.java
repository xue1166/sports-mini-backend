package com.example.demo.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.demo.entity.AttendanceInfo;
import com.example.demo.mapper.AttendanceMapper;
import com.example.demo.service.AttendanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AttendanceServiceImpl implements AttendanceService {
    @Autowired
    private AttendanceMapper attendanceMapper;
    @Override
    public List<AttendanceInfo> findByStudentId(long studentId){
        QueryWrapper<AttendanceInfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("student_id",studentId);
        return attendanceMapper.selectList(queryWrapper);
    }
    @Override
    public List<AttendanceInfo> findByClassId(long classId){
        QueryWrapper<AttendanceInfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("class_id", classId);
        return attendanceMapper.selectList(queryWrapper);
    }
    @Override
    public void record(Long studentId, Long classId, String type){
        AttendanceInfo attendanceInfo = new AttendanceInfo();
        attendanceInfo.setStudentId(studentId);
        attendanceInfo.setClassId(classId);
        attendanceInfo.setType(type);
        attendanceInfo.setCreateTime(LocalDateTime.now());
        attendanceMapper.insert(attendanceInfo);
    }
}
