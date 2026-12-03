package com.example.demo.service;

import com.example.demo.entity.Reminder;

import java.util.List;

public interface ReminderService {
    void generateReminder(Long classId);   // 核心:给某班生成提醒
    List<Reminder> listAll();
    void sendReminder(Long reminderId);
}
