package com.example.demo.controller;

import com.example.demo.common.Result;
import com.example.demo.entity.Reminder;
import com.example.demo.service.ReminderService;
import com.example.demo.service.UserService;
import com.example.demo.util.UserContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reminder")
public class ReminderController {
    @Autowired
    private ReminderService reminderService;
    @Autowired
    private UserService userService;
    @GetMapping("/get")
    public Result<List<Reminder>> listAll() {
        return Result.success(reminderService.listAll());
    }
    @PostMapping("/send/{reminderId}")
    public Result<String> send(@PathVariable Long reminderId) {
        Long userId = UserContext.getUserId();
        if (!userService.isTeacher(userId)) {return Result.error("无权限,只有老师能操作");}
        reminderService.sendReminder(reminderId);
        return Result.success("发送成功" + reminderId);
    }
    @PostMapping("/generate/{classId}")
    public Result<String> generate(@PathVariable Long classId) {
        Long userId = UserContext.getUserId();
        if (!userService.isTeacher(userId)) {return Result.error("无权限,只有老师能操作");}
        reminderService.generateReminder(classId);
        return Result.success("提醒成功" + classId);
    }
}
