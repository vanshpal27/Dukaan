package com.pro.Dukaan.Springbootmajor1.Dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JwtRequest {
     private  String email;
     private  String  password;
}
