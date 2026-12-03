package com.example.demo.controller;

import com.example.demo.common.Result;
import com.example.demo.entity.AttendanceInfo;
import com.example.demo.entity.Student;
import com.example.demo.mapper.StudentMapper;
import com.example.demo.service.AttendanceService;
import com.example.demo.service.UserService;
import com.example.demo.util.UserContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class AttendanceController {
    @Autowired
    private AttendanceService attendanceService;
    @Autowired
    private UserService userService;
    @Autowired
    private StudentMapper studentMapper;
    @GetMapping("/attendance/student/{studentId}")
    public Result<List<AttendanceInfo>> attendanceStudent(@PathVariable("studentId") Long studentId){
        Long userId = UserContext.getUserId();
        if (userService.isTeacher(userId)) {
            return Result.success(attendanceService.findByStudentId(studentId));
        }
        Student s = studentMapper.selectById(studentId);
        if (s != null && userId.equals(s.getParentId())) {
            return Result.success(attendanceService.findByStudentId(studentId));
        }
        return Result.error("无权限");
    }
    @GetMapping("/attendance/class/{classId}")
    public Result<List<AttendanceInfo>> attendanceClass(@PathVariable("classId") Long classId){
        Long userId = UserContext.getUserId();
        if (!userService.isTeacher(userId)) {return Result.error("无权限");}
        return Result.success(attendanceService.findByClassId(classId));
    }
}
