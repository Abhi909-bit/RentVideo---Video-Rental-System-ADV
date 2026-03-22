package com.example.RentVideo.Controller;

@RestController
@RequestMapping("/videos")
public class VideoController {

    @Autowired
    private VideoService service;

    @GetMapping
    public List<VideoEntity> getAll() {
        return service.getAllVideos();
    }
}
