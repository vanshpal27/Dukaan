package com.pro.Dukaan.Springbootmajor1.Dto;

import com.pro.Dukaan.Springbootmajor1.Entity.User;
import com.pro.Dukaan.Springbootmajor1.Extra.Provider;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDto {
    private String id;
    @Size(min = 2,max = 30,message = "Invalid name")
    private String name;
    @Pattern(regexp = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$",message = "Invalid email")
    @NotBlank(message = "Email required")
    private String email;
    @NotNull(message = "Password required")
    private String password;
    @Size(min = 4,max = 6,message = "Invalid gender")
    private String gender;
    private String image;
    private List<RoleDto> roleList;
    private Provider provider;


}
