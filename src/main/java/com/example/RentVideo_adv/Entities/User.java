package com.example.RentVideo_adv.Entities;

import org.springframework.data.annotation.Id;
import javax.persistence.Enumerated;
import javax.persistence.EnumType;

@Entity
public class User {
    @Id @GeneratedValue
    private Long id;

    private String email;
    private String password;
    private String firstName;
    private String lastName;

    @Enumerated(EnumType.STRING)
    private Role role;
}