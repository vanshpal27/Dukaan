package com.pro.Dukaan.Springbootmajor1.Controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pro.Dukaan.Springbootmajor1.Dto.OrderDto;
import com.pro.Dukaan.Springbootmajor1.Entity.*;
import com.pro.Dukaan.Springbootmajor1.Pagination.PageableResponse;
import com.pro.Dukaan.Springbootmajor1.Service.ServiceImplementation.OrderServiceImple;
import lombok.ToString;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultHandlers;

import java.util.Date;
import java.util.List;

import static java.io.IO.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private OrderServiceImple orderServiceImple;

    @Autowired
    private ModelMapper modelMapper;

    User user;
    Product product;
    Cart cart;
    CartProduct cartProduct;

    Order order;

    OrderProduct orderProduct;

    Role role;

    @BeforeEach
    public  void init()
    {
        role = Role.builder().id("qwerty").role("ROLE_NORMAL").build();
        user = User.builder().id("qwerty").name("xy").email("xxx.gmail").roleList(List.of(role)).build();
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

    private String convertObjectToString(Object object)
    {
        try
        {
            return new ObjectMapper().writeValueAsString(object);
        }
        catch (Exception x)
        {
            x.printStackTrace();
            return null;
        }
    }

    @Test
    public  void createTest() throws Exception {
        Mockito.when(orderServiceImple.createOrder(Mockito.any())).thenReturn(modelMapper.map(order, OrderDto.class));
        this.mockMvc.perform(MockMvcRequestBuilders.post("/order")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(convertObjectToString(order))
                        .accept(MediaType.APPLICATION_JSON))
                .andDo(MockMvcResultHandlers.print())
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").exists());
    }

    @Test
    public  void getTest() throws Exception {
//        PageableResponse<OrderDto> pageableResponse  = new PageableResponse();
//        pageableResponse.setContent(List.of(modelMapper.map(order,OrderDto.class)));
//        pageableResponse.setPageSize(3);
//        pageableResponse.setPageNumber(3);
//        pageableResponse.setTotalPages(6);
        List<OrderDto> list = List.of(modelMapper.map(order,OrderDto.class));
        Mockito.when(orderServiceImple.getAllOrderOfUser(Mockito.anyString())).thenReturn(list);
        this.mockMvc.perform(MockMvcRequestBuilders.get("/order/"+"qwerty")
                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(convertObjectToString(order))
                        .accept(MediaType.APPLICATION_JSON))
                .andDo(MockMvcResultHandlers.print())
                .andExpect(status().isAccepted());
//                .andExpect(jsonPath("$.name").exists());
    }
    @Test

    public  void getAll() throws Exception {
        PageableResponse<OrderDto> pageableResponse  = new PageableResponse();
        pageableResponse.setContent(List.of(modelMapper.map(order,OrderDto.class)));
        pageableResponse.setPageSize(3);
        pageableResponse.setPageNumber(3);
        pageableResponse.setTotalPages(6);
        Mockito.when(orderServiceImple.getAllOrder(Mockito.anyInt(),Mockito.anyInt(),Mockito.anyString(),Mockito.anyString())).thenReturn(pageableResponse);
        this.mockMvc.perform(MockMvcRequestBuilders.get("/order")
                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(convertObjectToString(order))
                        .accept(MediaType.APPLICATION_JSON))
                .andDo(MockMvcResultHandlers.print())
                .andExpect(status().isAccepted());
    }



}
