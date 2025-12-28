package com.pro.Dukaan.Springbootmajor1.Dto;

import lombok.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class CartDto {

    private String cartId;
    private Date createdAt;
    private UserDto user;
    private List<CartProductDto> cartProductList ;
}
