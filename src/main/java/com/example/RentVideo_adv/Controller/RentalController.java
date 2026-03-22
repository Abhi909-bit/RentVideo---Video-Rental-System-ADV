package com.example.RentVideo_adv.Controller;

import java.security.Principal;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.RentVideo_adv.Service.RentalService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/videos")
@RequiredArgsConstructor
public class RentalController {
    private final RentalService rentalService;

    @PostMapping("/{videoId}/rent")
    public ResponseEntity<String> rentVideo(
            @PathVariable Long videoId,
            Principal principal) {

        rentalService.rentVideo(videoId, principal.getName());
        return ResponseEntity.ok("Video rented successfully");
    }

    @PostMapping("/{videoId}/return")
    public ResponseEntity<String> returnVideo(
            @PathVariable Long videoId,
            Principal principal) {

        rentalService.returnVideo(videoId, principal.getName());
        return ResponseEntity.ok("Video returned successfully");
    }
}
