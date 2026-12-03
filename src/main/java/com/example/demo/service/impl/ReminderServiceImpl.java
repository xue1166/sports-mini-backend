package com.example.demo.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.demo.entity.ClassInfo;
import com.example.demo.entity.Reminder;
import com.example.demo.entity.Student;
import com.example.demo.mapper.ClassInfoMapper;
import com.example.demo.mapper.ReminderMapper;
import com.example.demo.mapper.StudentMapper;
import com.example.demo.service.ReminderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class ReminderServiceImpl implements ReminderService {
    @Autowired
    private ReminderMapper reminderMapper;
    @Autowired
    private ClassInfoMapper classInfoMapper;   // 注入「班级」Mapper
    @Autowired
    private StudentMapper studentMapper;       // 注入「学生」Mapper
    @Override
    public void generateReminder(Long classId) {
        //查询班级是否存在，不存在忽视
        ClassInfo classInfo = classInfoMapper.selectById(classId);
        if (classInfo == null) {
            return;
        }
        //返回查询班级的学生信息
        QueryWrapper<Student> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("class_id", classId);
        List<Student> students = studentMapper.selectList(queryWrapper);
        //把家长手机号集合起来
        List<String> phones = new ArrayList<>();
        for (Student s : students) {
            if (s.getParentPhone() != null && !s.getParentPhone().isEmpty()) {
                phones.add(s.getParentPhone());
            }
        }
        String recipient = String.join(",", phones);
        //拼提醒内容
        String content = classInfo.getClassName() + "快到时间上课了，上课地点是" + classInfo.getLocation();
        //存进reminder表
        Reminder reminder = new Reminder();
        reminder.setClassId(classId);
        reminder.setContent(content);
        reminder.setRecipient(recipient);
        reminder.setStatus(0);
        reminderMapper.insert(reminder);
    }
    @Override
    public List<Reminder> listAll(){
        return reminderMapper.selectList(null);
    }
    @Override
    public void sendReminder(Long reminderId) {
        Reminder reminder = reminderMapper.selectById(reminderId);
        if (reminder == null) {
            return;
        }
        System.out.println("发给手机号：" + reminder.getRecipient());
        System.out.println("发送内容为：" + reminder.getContent());
        reminder.setStatus(1);
        reminderMapper.updateById(reminder);
    }
}
