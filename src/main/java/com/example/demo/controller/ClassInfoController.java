package com.example.demo.controller;

import com.example.demo.common.Result;
import com.example.demo.entity.ClassInfo;
import com.example.demo.service.ClassInfoService;
import com.example.demo.service.UserService;
import com.example.demo.util.UserContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/class")
public class ClassInfoController {
    @Autowired
    private ClassInfoService classInfoService;
    @Autowired
    private UserService userService;
    @GetMapping("/get")
    public Result<List<ClassInfo>> getClassInfo(){
        return Result.success(classInfoService.listAll());
    }
    @PostMapping("/create")
    public Result<String> create(@RequestBody ClassInfo classInfo) {
        Long userId = UserContext.getUserId();
        if (!userService.isTeacher(userId)) {
            return Result.error("无权限,只有老师能建班级");
        }
        classInfoService.createClassInfo(classInfo);
        return Result.success("创建成功，班级id=" + classInfo.getId());   // id 已被回填,返回给你看
    }
    @GetMapping("/{id}")
    public Result<ClassInfo> getById(@PathVariable Long id) {return Result.success(classInfoService.getById(id));}
    @PutMapping("/update")
    public Result<String> update(@RequestBody ClassInfo classInfo) {
        Long userId = UserContext.getUserId();
        if (!userService.isTeacher(userId)) {
            return Result.error("无权限，只能老师修改班级");
        }
        classInfoService.updateClassInfo(classInfo);
        return Result.success("修改成功，班级id=" + classInfo.getId());
    }
    @DeleteMapping("/{id}")
    public Result<String> ClassInfoDelete(@PathVariable Long id) {
        Long userId = UserContext.getUserId();
        if (!userService.isTeacher(userId)) {
            return Result.error("无权限，只能老师删除班级");
        }
        classInfoService.deleteClassInfo(id);
        return Result.success("删除成功，班级id=" + id);
    }
}
