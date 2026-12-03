package com.example.demo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.entity.Student;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

public interface StudentMapper extends BaseMapper<Student> {
    //数据库内操作，变成原子语句
    @Update("UPDATE student SET class_hours = class_hours - 1 WHERE id = #{id} AND class_hours > 0")
    int decrementClassHours(@Param("id") Long id);
}
