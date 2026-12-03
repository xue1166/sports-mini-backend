package com.example.demo.config;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.demo.entity.ClassInfo;
import com.example.demo.mapper.ClassInfoMapper;
import com.example.demo.service.ReminderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class ReminderScheduler {
    @Autowired
    private ReminderService reminderService;
    @Autowired
    private ClassInfoMapper classInfoMapper;
    @Scheduled(fixedRate = 6000)
    public void schedule() {
        QueryWrapper<ClassInfo> wrapper = new QueryWrapper<>();
        wrapper.eq("reminded", 0);
        List<ClassInfo> dueClass = classInfoMapper.selectList(wrapper);
        for (ClassInfo c : dueClass) {
            if (c.getClassTime() == null || c.getLeadMinutes() == null){
                continue;
            }
            LocalDateTime now = LocalDateTime.now();
            LocalDateTime remindAt = c.getClassTime().minusMinutes(c.getLeadMinutes());
            if (remindAt.isBefore(now) || remindAt.equals(now)) {
                reminderService.generateReminder(c.getId());
                c.setReminded(1);
                classInfoMapper.updateById(c);
            }
        }
    }
}
