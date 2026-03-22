package com.example.RentVideo_adv.Entities;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;

@Entity
public class Rental {
    @Id @GeneratedValue
    private Long id;

    @ManyToOne
    private User user;

    @ManyToOne
    private Video video;

    private LocalDateTime rentedAt;
    private LocalDateTime returnedAt;
}
