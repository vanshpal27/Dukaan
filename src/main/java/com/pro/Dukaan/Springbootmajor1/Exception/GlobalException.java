package com.pro.Dukaan.Springbootmajor1.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@ControllerAdvice
public class GlobalException {

    @ExceptionHandler(ResourceNotFound.class)
    public ResponseEntity<ResourceNotFound> resource(ResourceNotFound resourceNotFound)
    {
        ResourceNotFound resourceNotFound1 = ResourceNotFound.builder().message(resourceNotFound.getMessage()).httpStatus(HttpStatus.NOT_FOUND).build();
        return  new ResponseEntity<>(resourceNotFound1, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(BadRequestException.class)
    public  ResponseEntity<BadRequestException> bad(BadRequestException badRequestException)
    {
        BadRequestException badRequestException1 = BadRequestException.builder().message(badRequestException.getMessage()).httpStatus(HttpStatus.BAD_REQUEST).build();
        return  new ResponseEntity<>(badRequestException1,HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public  ResponseEntity<Map<String,Object>> argument(MethodArgumentNotValidException ex)
    {
        List<ObjectError> objectErrorList = ex.getBindingResult().getAllErrors();
        Map<String,Object> response= new HashMap<>();
                objectErrorList.stream().forEach(objectError -> {
                    String message = objectError.getDefaultMessage();
                    String field = ((FieldError) objectError).getField();
                    response.put(field, message);
                });
            return new ResponseEntity<>(response,HttpStatus.NOT_FOUND);
    }
}
