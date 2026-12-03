package com.example.demo.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.demo.entity.Student;
import com.example.demo.mapper.AttendanceMapper;
import com.example.demo.mapper.StudentMapper;
import com.example.demo.service.AttendanceService;
import com.example.demo.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    private StudentMapper studentMapper;
    @Autowired
    private AttendanceService attendanceService;
    @Override
    public void createStudent(Student student) {
        studentMapper.insert(student);
    }
    @Override
    public List<Student> listAll() {
        return studentMapper.selectList(null);
    }
    @Override
    public List<Student> listByClassId(Long classId) {
        QueryWrapper<Student> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("class_id", classId);
        return studentMapper.selectList(queryWrapper);
    }
    @Override
    public void updateStudent(Student student) {
        studentMapper.updateById(student);
    }
    @Override
    public void deleteStudent(Long id) {
        studentMapper.deleteById(id);
    }
    @Override
    @Transactional//保证原子性
    public String absenceStudent(Long id) {
        Student student = studentMapper.selectById(id);
        if(student == null){return "学生不存在";}
        attendanceService.record(id, student.getClassId(), "absent");
        return "缺勤已记录";
    }
    @Override
    @Transactional
    public String attendanceStudent(Long id) {
        Student student = studentMapper.selectById(id);   // 只用来拿 classId 和判断存在
        if (student == null) {return "学生不存在";}
        int rows = studentMapper.decrementClassHours(id); // ← 原子扣减,一条SQL
        if (rows == 0) {
            return "课时不存在或课时已经减到0";
        }
        attendanceService.record(id, student.getClassId(), "present");
        return "出勤成功";
    }
    @Override
    public List<Student> listByParentId(Long parentId) {
        QueryWrapper<Student> w = new QueryWrapper<>();
        w.eq("parent_id", parentId);
        return studentMapper.selectList(w);
    }
}
