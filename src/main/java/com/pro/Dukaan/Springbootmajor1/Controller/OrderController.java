package com.pro.Dukaan.Springbootmajor1.Controller;

import com.pro.Dukaan.Springbootmajor1.Dto.OrderDto;
import com.pro.Dukaan.Springbootmajor1.Entity.Order;
import com.pro.Dukaan.Springbootmajor1.Extra.CreateOrderRequest;
import com.pro.Dukaan.Springbootmajor1.Pagination.PageableResponse;
import com.pro.Dukaan.Springbootmajor1.Service.ServiceImplementation.OrderServiceImple;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.persistence.Entity;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/order")
@RestController
@SecurityRequirement(name = "bearerScheme")
@Tag(name = "OrderController",description = "API's for order operation")
public class OrderController {

    @Autowired
    private OrderServiceImple orderServiceImple;

    @PostMapping
    @Operation(summary = "Crate order",description = "API for creating order")
    public ResponseEntity<OrderDto> create(@RequestBody  CreateOrderRequest createOrderRequest)
    {
        return new ResponseEntity<>(orderServiceImple.createOrder(createOrderRequest), HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "delete order",description = "API for deleting order")
    public ResponseEntity<String> delete(@PathVariable String id)
    {
        orderServiceImple.removeOrder(id);
        return new ResponseEntity<>("Successfully Deleted!!",HttpStatus.ACCEPTED);

    }

    @GetMapping("/{id}")
    @Operation(summary = "Get order",description = "API for get order")
    public  ResponseEntity<List<OrderDto>> get(@PathVariable String id)
    {
        return  new ResponseEntity<>(orderServiceImple.getAllOrderOfUser(id),HttpStatus.ACCEPTED);
    }

    @GetMapping
    @Operation(summary = "Get all order",description = "API for getting all order")
    private ResponseEntity<PageableResponse<OrderDto>> getAll(@RequestParam(value = "pageNumber",defaultValue = "0",required = false) int pageNumber, @RequestParam(value = "pageSize",defaultValue = "2",required = false) int pageSize, @RequestParam(value = "sortBy",defaultValue = "name",required = false)String by, @RequestParam(value = "sortDir",defaultValue = "asc",required = false) String dir)

    {
        return  new ResponseEntity<>(orderServiceImple.getAllOrder(pageNumber,pageSize,by,dir),HttpStatus.ACCEPTED);
    }
}
