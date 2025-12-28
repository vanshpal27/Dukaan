package com.pro.Dukaan.Springbootmajor1.Dto;

import com.pro.Dukaan.Springbootmajor1.Entity.OrderProduct;
import com.pro.Dukaan.Springbootmajor1.Entity.User;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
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
public class OrderDto {

    private String Id;
    @Size(min = 2,max = 30,message = "Invalid name")
    @NotBlank(message = "Name required")
    private String name;
    @Size(min = 2,max = 40,message = "Invalid address")
    private  String address;
    private  int number;
    private String orderStatus = "Pending";
    private boolean paymentStatus = false;
    private int totalAmount;
    private Date addedDate ;
    private Date deliveredDate;
    private List<OrderProductDto> orderProductList ;

}
