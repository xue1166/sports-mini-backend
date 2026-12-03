package com.example.demo.controller;

import com.example.demo.common.Result;
import com.example.demo.entity.ClassInfo;
import com.example.demo.service.ParentService;
import com.example.demo.service.UserService;
import com.example.demo.util.UserContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/parent")
public class ParentController {
    @Autowired
    private ParentService parentService;
    @Autowired
    private UserService userService;
    @GetMapping("/{parentId}/schedule")
    public Result<List<ClassInfo>> getSchedule(@PathVariable Long parentId) {
        Long userId = UserContext.getUserId();
        if (!userService.isParent(userId) || !userId.equals(parentId)) {
            return Result.error("无权限");
        }
        return Result.success(parentService.getMySchedule(parentId));
    }
}
