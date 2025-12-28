package com.pro.Dukaan.Springbootmajor1.Dto;

import lombok.*;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JwtResponse {

    private  String token;
    private  UserDto userDto;
    private  RefreshTokenDto refreshTokenDto;

}
