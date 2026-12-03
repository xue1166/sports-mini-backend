package com.example.demo.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@TableName("class_info")
@NoArgsConstructor
@AllArgsConstructor
public class ClassInfo {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String className;
    private LocalDateTime createTime;
    private String location;
    private LocalDateTime classTime;
    private Integer leadMinutes;
    private Integer reminded;
}
