package com.example.demo.service;

import com.example.demo.entity.ClassInfo;
import com.example.demo.entity.Video;

import java.util.List;

public interface VideoService {
    void saveVideo(Video video);
    void deleteVideo(Long id);
    Video getById(Long id);
    List<Video> listAll();
}
