package com.pro.Dukaan.Springbootmajor1.Entity;

import jakarta.persistence.*;
import lombok.*;


@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderProduct
{

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private int id;
    @OneToOne
    @JoinColumn(name = "product_Id")
    private Product product;
    private int quantity;
    private int totalPrice;
    @ManyToOne
    @JoinColumn(name = "order_Id")
    private Order order;

}
