package com.pro.Dukaan.Springbootmajor1.Dto;

import com.pro.Dukaan.Springbootmajor1.Entity.Order;
import com.pro.Dukaan.Springbootmajor1.Entity.Product;
import jakarta.persistence.*;
import lombok.*;


@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@Data
public class OrderProductDto {


    private int id;
    private ProductDto product;
    private int quantity;
    private int totalPrice;
    private OrderDto order;

}
