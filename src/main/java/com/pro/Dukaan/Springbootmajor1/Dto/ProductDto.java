package com.pro.Dukaan.Springbootmajor1.Dto;

import com.pro.Dukaan.Springbootmajor1.Entity.Category;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Data
public class ProductDto {

    private String id;
    @Size(min = 2,max = 30,message = "Invalid message")
    @NotBlank(message = "Title required")
    private String title;
    @Size(min = 2,max = 40,message = "Invalid message")
    private  String description;
    private  int MRP;
    private  int SP;
    private  int quantity;
    private Date addedDate;
    private boolean inStock;
    private String image;
    private CategoryDto category;

}
