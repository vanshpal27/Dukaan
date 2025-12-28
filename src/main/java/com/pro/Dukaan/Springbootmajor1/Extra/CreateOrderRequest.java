package com.pro.Dukaan.Springbootmajor1.Extra;

import com.pro.Dukaan.Springbootmajor1.Dto.OrderProductDto;
import lombok.*;

import java.nio.Buffer;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateOrderRequest {
    private  String userId;
    private  String cartId;
    private String address;
    private String name;
    private int number;
    private String orderStatus = "Pending";
    private boolean paymentStatus = false;
    private Date deliveredDate;


}
