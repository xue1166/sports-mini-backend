package com.example.demo.controller;

import com.example.demo.common.Result;
import com.example.demo.entity.Student;
import com.example.demo.service.StudentService;
import com.example.demo.service.UserService;
import com.example.demo.util.UserContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {
    @Autowired
    private StudentService studentService;
    @Autowired
    private UserService userService;
    // 增:POST /student/create
    @PostMapping("/create")
    public Result<String> create(@RequestBody Student student) {
        Long userId = UserContext.getUserId();
        if (!userService.isTeacher(userId)) {return Result.error("无权限,只有老师能添加学生");}
        studentService.createStudent(student);
        return Result.success("创建成功,学生id=" + student.getId());
    }
    // 查全部:GET /student/get
    @GetMapping("/get")
    public Result<List<Student>> listAll() {
        return Result.success(studentService.listAll());
    }
    // 查某班级的学生:GET /student/class/{classId}
    @GetMapping("/class/{classId}")
    public Result<List<Student>> listByClassId(@PathVariable Long classId) {
        return Result.success(studentService.listByClassId(classId));
    }
    //改
    @PutMapping("/update")
    public Result<String> update(@RequestBody Student student) {
        Long userId = UserContext.getUserId();
        if (!userService.isTeacher(userId)) {
            return Result.error("无权限,只有老师能改学生");
        }
        studentService.updateStudent(student);
        return Result.success("修改成功" + student.getId());
    }
    //删除
    @DeleteMapping("/{id}")
    public Result<String> delete(@PathVariable Long id) {
        Long userId = UserContext.getUserId();
        if (!userService.isTeacher(userId)) {
            return Result.error("无权限,只有老师能删学生");
        }
        studentService.deleteStudent(id);
        return Result.success("删除成功" + id);
    }
    //出勤
    @PostMapping("/attendance/{id}")
    public Result<String> listByAttendenceId(@PathVariable Long id) {
        Long userId = UserContext.getUserId();
        if (!userService.isTeacher(userId)) {
            return Result.error("无权限,只有老师能操作");
        }
        return Result.success(studentService.attendanceStudent(id));
    }
    //缺勤
    @PostMapping("/absence/{id}")
    public Result<String> listByAbsence(@PathVariable Long id) {
        Long userId = UserContext.getUserId();
        if (!userService.isTeacher(userId)) {
            return Result.error("无权限,只有老师能操作");
        }
        return Result.success(studentService.absenceStudent(id));
    }
    @GetMapping("/parent/{parentId}")
    public Result<List<Student>> listByParent(@PathVariable Long parentId) {
        Long userId = UserContext.getUserId();
        if (!userService.isTeacher(userId) && !userId.equals(parentId)) {
            return Result.error("无权限");
        }
        return Result.success(studentService.listByParentId(parentId));
    }
}
