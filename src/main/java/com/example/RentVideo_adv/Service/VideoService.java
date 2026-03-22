package com.example.RentVideo.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.RentVideo.Entities.VideoEntity;

@Service
public class VideoService {

    @Autowired
    private VideoRepository videoRepo;

    public List<VideoEntity> getAllVideos() {
        return videoRepo.findAll();
    }

    public VideoEntity create(VideoEntity video) {
        return videoRepo.save(video);
    }

    public VideoEntity update(Long id, VideoEntity newVideo) {

        VideoEntity video = videoRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Video not found"));

        video.setTitle(newVideo.getTitle());
        video.setDirector(newVideo.getDirector());
        video.setGenre(newVideo.getGenre());

        return videoRepo.save(video);
    }

    public void delete(Long id) {
        videoRepo.deleteById(id);
    }
}
