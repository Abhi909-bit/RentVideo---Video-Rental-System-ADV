package com.example.RentVideo_adv.Entities;

import org.springframework.data.annotation.Id;
import javax.persistence.Enumerated;
import javax.persistence.EnumType;

@Entity
public class Video {
    @Id @GeneratedValue
    private Long id;

    private String title;
    private String director;
    private String genre;
    private boolean available = true;
}
