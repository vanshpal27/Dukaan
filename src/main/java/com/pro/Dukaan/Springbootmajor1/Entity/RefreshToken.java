package com.pro.Dukaan.Springbootmajor1.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Builder
public class RefreshToken {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private int id;
    private  String token;
    private Instant expiryDate;
    @OneToOne
    private  User user;
}
