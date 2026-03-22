package com.example.RentVideo.Controller;

@RestController
@RequestMapping("/admin/videos")
public class AdminController {

    @Autowired
    private VideoService service;

    @PostMapping
    public VideoEntity create(@RequestBody VideoEntity video) {
        return service.create(video);
    }

    @PutMapping("/{id}")
    public VideoEntity update(@PathVariable Long id, @RequestBody VideoEntity v) {
        return service.update(id, v);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
