package com.pro.Dukaan.Springbootmajor1.Dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Data
public class CartProductDto {

    private int cartProductId;
    private ProductDto product;
    private int quantity;
    private int totalPrice;

}
