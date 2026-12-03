package com.example.demo.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@TableName("student")
@NoArgsConstructor
@AllArgsConstructor
public class Student {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long classId;          // class_id → classId
    private String name;           // 姓名(无下划线)
    private Integer age;           // 年龄(INT → Integer)
    private String parentPhone;    // parent_phone → parentPhone
    private LocalDateTime createTime;
    private Long parentId;
    private String level;
    private Integer classHours;
}
