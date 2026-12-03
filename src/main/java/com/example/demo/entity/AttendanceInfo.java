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
@TableName("attendance_info")
public class AttendanceInfo {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String type;
    private Long studentId;
    private Long classId;
    private LocalDateTime createTime;
}
