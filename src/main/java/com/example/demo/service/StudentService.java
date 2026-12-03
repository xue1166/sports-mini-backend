package com.example.demo.service;

import com.example.demo.entity.Student;

import java.util.List;

public interface StudentService {
    void createStudent(Student student);
    List<Student> listAll();
    List<Student> listByClassId(Long classId);
    void updateStudent(Student student);
    void deleteStudent(Long id);
    String absenceStudent(Long id);
    String attendanceStudent(Long id);
    List<Student> listByParentId(Long parentId);
}
