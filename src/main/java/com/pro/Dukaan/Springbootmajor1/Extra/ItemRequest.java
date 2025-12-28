package com.pro.Dukaan.Springbootmajor1.Extra;

import com.pro.Dukaan.Springbootmajor1.Entity.Product;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ItemRequest {

    private String productId;
    private int quantity;
}
