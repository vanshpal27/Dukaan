package com.pro.Dukaan.Springbootmajor1.Entity;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.validation.FieldError;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "orders")
@Builder
public class Order {

    @Id
    @Column(name = "order_Id")
    private String Id;
    private String name;
    private  String address;
    private  int number;
    private String orderStatus;
    private boolean paymentStatus;
    private Date addedDate;
    private Date deliveredDate;
    private int totalAmount;
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "userId")
    private User user;
    @OneToMany(mappedBy = "order",cascade = CascadeType.ALL,fetch = FetchType.EAGER)
    @Column(name = "orderProductList")
    private List<OrderProduct> orderProductList = new ArrayList<>();

}
