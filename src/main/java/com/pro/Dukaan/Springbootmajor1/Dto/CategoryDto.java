package com.pro.Dukaan.Springbootmajor1.Dto;

import com.pro.Dukaan.Springbootmajor1.Entity.Product;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CategoryDto {

    private String Id;
    @Size(min = 2,max = 30,message = "Invalid message")
    @NotBlank(message = "Title required")
    private String title;
    @Size(min = 2,max = 40,message = "Invalid message")
    private String description;

}
