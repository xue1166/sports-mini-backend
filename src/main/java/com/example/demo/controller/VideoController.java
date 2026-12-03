package com.example.demo.controller;

import com.example.demo.common.Result;
import com.example.demo.entity.Video;
import com.example.demo.service.UserService;
import com.example.demo.service.VideoService;
import com.example.demo.util.UserContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/video")
public class VideoController {
    @Autowired
    private VideoService videoService;
    @Autowired
    private UserService userService;
    @Value("${upload.dir}")
    private String uploadDir;
    @PostMapping("/upload")
    public Result<String> saveVideo(@RequestParam("file") MultipartFile file, @RequestParam String title){
        Long userId = UserContext.getUserId();
        if (!userService.isTeacher(userId)) {
            return Result.error("只有老师可以操作");
        }
        //生成唯一文件名
        String original = file.getOriginalFilename();
        String ext = "";
        if (original != null && original.contains(".")) {
            ext = original.substring(original.lastIndexOf("."));
        }
        String filename = System.currentTimeMillis() + ext;
        //存进硬盘
        File dir = new File(uploadDir);
        if (!dir.exists()) {dir.mkdirs();}
        try {
            file.transferTo(new File(dir, filename));
        }catch (IOException e){
            return Result.error("上传失败");
        }
        //存进数据库
        Video video = new Video();
        video.setTitle(title);
        video.setCreateTime(LocalDateTime.now());
        video.setFilename(filename);
        videoService.saveVideo(video);
        return Result.success("上传成功");
    }
    @DeleteMapping("/{id}")
    public Result<String> deleteVideo(@PathVariable Long id){
        Long userId = UserContext.getUserId();
        if (!userService.isTeacher(userId)) {
            return Result.error("只有老师可以操作");
        }
        videoService.deleteVideo(id);
        return Result.success("删除成功");
    }
    @GetMapping("/list")
    public Result<List<Video>> listVideo(){return Result.success(videoService.listAll());}
}
