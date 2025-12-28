package com.pro.Dukaan.Springbootmajor1.Service;

import com.pro.Dukaan.Springbootmajor1.Dto.OrderDto;
import com.pro.Dukaan.Springbootmajor1.Extra.CreateOrderRequest;
import com.pro.Dukaan.Springbootmajor1.Pagination.PageableResponse;

import java.util.List;

public interface OrderService {

    public OrderDto createOrder(CreateOrderRequest createOrderRequest);
    public  void removeOrder(String orderId);
    public List<OrderDto> getAllOrderOfUser(String userId);
    public PageableResponse<OrderDto> getAllOrder(int pageNumber,int pageSize,String sortBy,String dir );


}
