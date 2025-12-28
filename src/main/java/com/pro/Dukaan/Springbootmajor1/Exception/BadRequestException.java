package com.pro.Dukaan.Springbootmajor1.Exception;

import com.pro.Dukaan.Springbootmajor1.Pagination.PageableResponse;
import lombok.*;
import org.springframework.http.HttpStatus;

@Builder
@Setter
@Getter
@AllArgsConstructor
public class BadRequestException extends  RuntimeException {
    private String message;
   private  HttpStatus httpStatus;

    public BadRequestException()
    {
        super("BadRequestException");
    }

    public BadRequestException(String message)
    {
        super(message);
    }
}
