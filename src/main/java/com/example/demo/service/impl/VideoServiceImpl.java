package com.example.demo.service.impl;

import com.example.demo.entity.Video;
import com.example.demo.mapper.ClassInfoMapper;
import com.example.demo.mapper.VideoMapper;
import com.example.demo.service.VideoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VideoServiceImpl implements VideoService {
    @Autowired
    private VideoMapper videoMapper;
    @Override
    public void saveVideo(Video video) {videoMapper.insert(video);}
    @Override
    public void deleteVideo(Long id) {videoMapper.deleteById(id);}
    @Override
    public List<Video> listAll(){return videoMapper.selectList(null);}
    @Override
    public Video getById(Long id){return videoMapper.selectById(id);}
}
