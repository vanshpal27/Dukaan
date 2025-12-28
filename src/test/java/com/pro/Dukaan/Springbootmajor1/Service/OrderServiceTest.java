package com.pro.Dukaan.Springbootmajor1.Service;

import com.pro.Dukaan.Springbootmajor1.Dto.OrderDto;
import com.pro.Dukaan.Springbootmajor1.Entity.*;
import com.pro.Dukaan.Springbootmajor1.Extra.CreateOrderRequest;
import com.pro.Dukaan.Springbootmajor1.Pagination.PageableResponse;
import com.pro.Dukaan.Springbootmajor1.Repositery.CartRepo;
import com.pro.Dukaan.Springbootmajor1.Repositery.OrderRepo;
import com.pro.Dukaan.Springbootmajor1.Repositery.UserRepo;
import com.pro.Dukaan.Springbootmajor1.Service.ServiceImplementation.OrderServiceImple;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@SpringBootTest
public class OrderServiceTest {


    @MockitoBean
    private UserRepo userRepo;

    @MockitoBean
    private CartRepo cartRepo;

    @MockitoBean
    private OrderRepo orderRepo;

    @Autowired
    private OrderServiceImple orderServiceImple;

    @Autowired
    private ModelMapper modelMapper;

    User user;
    Product product;
    Cart cart;
    CartProduct cartProduct;

    Order order;

    OrderProduct orderProduct;



    @BeforeEach
    public  void init()
    {
        user = User.builder().id("qwerty").name("xy").email("xxx.gmail").build();
        product = Product.builder().id("qwerty").title("Soap").quantity(2).SP(3).MRP(3).build();
        cartProduct =   CartProduct.builder()
                .cartProductId(1)
                .quantity(product.getQuantity())
                .totalPrice(product.getQuantity() * product.getSP())
                .cart(cart)
                .product(product)
                .build();
        cart = Cart.builder().cartId("qwerty").user(user).cartProductList(List.of(cartProduct)).createdAt(new Date()).build();
        orderProduct = OrderProduct.builder().id(1).product(product).totalPrice(3).quantity(3).build();

        order = Order.builder().Id("qwerty").paymentStatus(true).orderProductList(List.of(orderProduct)).user(user).name("vansh").build();

    }


    @Test
    public  void createOrderTest()
    {
        Mockito.when(userRepo.findById(Mockito.anyString())).thenReturn(Optional.of(user));
        Mockito.when(cartRepo.findById(Mockito.anyString())).thenReturn(Optional.of(cart));
        Mockito.when(orderRepo.save(Mockito.any())).thenReturn(order);
        CreateOrderRequest createOrderRequest = CreateOrderRequest.builder().cartId("qwerty").userId("qwerty").build();
        OrderDto orderDto = orderServiceImple.createOrder(createOrderRequest);
        Assertions.assertEquals("vansh",orderDto.getName());

    }


    @Test
    public void getAllOrderOfUserTest()
    {
        Mockito.when(userRepo.findById(Mockito.anyString())).thenReturn(Optional.of(user));
        Mockito.when(orderRepo.findByUser(Mockito.any())).thenReturn(List.of(order));

        List<OrderDto> orderDtoList = orderServiceImple.getAllOrderOfUser("sd");
        Assertions.assertEquals(1,orderDtoList.size());
    }

    @Test
    public  void removeOrderTest()
    {
       Mockito.when(orderRepo.findById(Mockito.anyString())).thenReturn(Optional.of(order));
       orderServiceImple.removeOrder("qwerty");
       Mockito.verify(orderServiceImple,Mockito.times(1)).removeOrder("qwerty");
    }

    @Test
    public void getAllOrderTest()
    {
        Page<Order> page = new PageImpl<>(List.of(order));
        Mockito.when(orderRepo.findAll((Pageable)Mockito.any())).thenReturn(page);
        PageableResponse<OrderDto> pageableResponse = orderServiceImple.getAllOrder(2,3,"name","asc");
        Assertions.assertEquals(1,pageableResponse.getContent().size());
    }
}
