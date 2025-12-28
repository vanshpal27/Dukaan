package com.pro.Dukaan.Springbootmajor1.Dto;

import lombok.Data;

import java.time.Instant;

@Data
public class RefreshTokenDto {

    private int id;
    private  String token;
    private Instant expiryDate;

}
