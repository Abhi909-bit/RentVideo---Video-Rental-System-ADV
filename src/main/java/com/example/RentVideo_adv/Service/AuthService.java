package com.example.RentVideo_adv.Service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.example.RentVideo_adv.Entities.Rental;
import com.example.RentVideo_adv.Entities.Video;
import com.example.RentVideo_adv.Repository.RentalRepository;
import com.example.RentVideo_adv.Repository.UserRepository;
import com.example.RentVideo_adv.Repository.VideoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final RentalRepository rentalRepo;
    private final UserRepository userRepo;
    private final VideoRepository videoRepo;

    public void rentVideo(Long videoId, String email) {

        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Video video = videoRepo.findById(videoId)
                .orElseThrow(() -> new RuntimeException("Video not found"));

        long activeRentals = rentalRepo.countByUserAndReturnedAtIsNull(user);

        if (activeRentals >= 2) {
            throw new RuntimeException("Max 2 active rentals allowed");
        }

        if (!video.isAvailable()) {
            throw new RuntimeException("Video not available");
        }

        Rental rental = new Rental();
        rental.setUser(user);
        rental.setVideo(video);
        rental.setRentedAt(LocalDateTime.now());

        video.setAvailable(false);

        rentalRepo.save(rental);
    }

    public void returnVideo(Long videoId, String email) {

        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Video video = videoRepo.findById(videoId)
                .orElseThrow(() -> new RuntimeException("Video not found"));

        Rental rental = rentalRepo
                .findByUserAndVideoAndReturnedAtIsNull(user, video)
                .orElseThrow(() -> new RuntimeException("Active rental not found"));

        rental.setReturnedAt(LocalDateTime.now());
        video.setAvailable(true);

        rentalRepo.save(rental);
    }
}
