package com.pro.Dukaan.Springbootmajor1.Exception;


import lombok.*;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

@Builder
@Getter
@Setter

@AllArgsConstructor
public class ResourceNotFound extends  RuntimeException {
    String message;
    HttpStatus httpStatus;
    public  ResourceNotFound()
    {
        super("ResourceNotFoundException");
    }
    public ResourceNotFound(String message)
    {
        super(message);
    }


}
