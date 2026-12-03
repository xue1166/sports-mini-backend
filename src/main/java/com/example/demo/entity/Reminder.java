package com.example.demo.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName("reminder")
public class Reminder {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long classId;               // class_id
    private String content;             // 提醒内容
    private String recipient;           // 接收人手机号(逗号分隔)
    private Integer leadMinutes;        // lead_minutes 提前量
    private LocalDateTime remindTime;   // remind_time 实际提醒时间
    private Integer status;             // 0未发 1已发
    private LocalDateTime createTime;
}
