package com.example.demo.service;

import com.example.demo.entity.AttendanceInfo;

import java.util.List;

public interface AttendanceService {
    List<AttendanceInfo> findByStudentId(long studentId);
    List<AttendanceInfo> findByClassId(long classId);
    void record(Long studentId, Long classId, String type);
}
