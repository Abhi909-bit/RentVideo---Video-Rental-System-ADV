package com.example.RentVideo.Controller;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserService service;

    @PostMapping("/register")
    public UserEntity register(@RequestBody UserEntity user) {
        return service.register(user);
    }
}
