package com.pro.Dukaan.Springbootmajor1.Controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pro.Dukaan.Springbootmajor1.Dto.CartDto;
import com.pro.Dukaan.Springbootmajor1.Dto.ProductDto;
import com.pro.Dukaan.Springbootmajor1.Entity.*;
import com.pro.Dukaan.Springbootmajor1.Extra.ItemRequest;
import com.pro.Dukaan.Springbootmajor1.Service.ServiceImplementation.CartServiceImple;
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
import org.springframework.test.web.servlet.ResultMatcher;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.List;

import static org.springframework.test.web.client.match.MockRestRequestMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@AutoConfigureMockMvc
@SpringBootTest
public class CartControllerTest {

    @MockitoBean
    private CartServiceImple cartServiceImple;

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ModelMapper modelMapper;

    User user;
    Product product;
    Cart cart;
    CartProduct cartProduct;
    Role role;

    @BeforeEach
    public void init() {
        role = Role.builder().id("dsfsf").role("ROLE_NORMAL").build();
        user = User.builder().id("qwerty").name("xy").email("xxx.gmail").roleList(List.of(role)).build();
        product = Product.builder().id("qwerty").title("Soap").quantity(2).SP(3).MRP(3).build();
        cartProduct = CartProduct.builder()
                .cartProductId(1)
                .quantity(product.getQuantity())
                .totalPrice(product.getQuantity() * product.getSP())
                .cart(cart)
                .product(product)
                .build();
        cart = Cart.builder().cartId("qwerty").user(user).cartProductList(List.of(cartProduct)).createdAt(new Date()).build();
    }

    public String convertObjectToString(Object object) {
        try {
            return new ObjectMapper().writeValueAsString(object);
        } catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    @Test
    public void addingCartProductToCartTest() throws Exception {

        Mockito.when(cartServiceImple.addingCartProductToCart(Mockito.anyString(), (ItemRequest) Mockito.any())).thenReturn(modelMapper.map(cart, CartDto.class));

        this.mockMvc.perform(MockMvcRequestBuilders.post("/cart/" + "fdg").
                        contentType(MediaType.APPLICATION_JSON)
                        .content(convertObjectToString(cart))
                        .accept(MediaType.APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isCreated())
                .andExpect(MockMvcResultMatchers.jsonPath("$.user").exists());
    }

    @Test
    public void removingCartProductFromCartTest() throws Exception {
        Mockito.when(cartServiceImple.removingCartProductFromCart(Mockito.anyString(), Mockito.anyInt())).thenReturn(modelMapper.map(cart, CartDto.class));
        this.mockMvc.perform(MockMvcRequestBuilders.delete("/cart/user/qwerty/1").
                        contentType(MediaType.APPLICATION_JSON)
                        .content(convertObjectToString(cart))
                        .accept(MediaType.APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isAccepted())
                .andExpect(MockMvcResultMatchers.jsonPath("$.user").exists());
    }

    @Test
    public  void deleteAllCartPro() throws Exception {
        Mockito.when(cartServiceImple.removeAllCartProducts(Mockito.anyString())).thenReturn(modelMapper.map(cart,CartDto.class));
        this.mockMvc.perform(MockMvcRequestBuilders.delete("/cart/All/" + "qwerty").
                        contentType(MediaType.APPLICATION_JSON)
                        .content(convertObjectToString(cart))
                        .accept(MediaType.APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isAccepted())
                .andExpect(MockMvcResultMatchers.jsonPath("$.user").exists());
    }

    @Test
    public void  getTest() throws Exception {
        Mockito.when(cartServiceImple.getCart(Mockito.anyString())).thenReturn(modelMapper.map(cart,CartDto.class));
        this.mockMvc.perform(MockMvcRequestBuilders.get("/cart/"+"qwerty").
                        contentType(MediaType.APPLICATION_JSON)
                        .content(convertObjectToString(cart))
                        .accept(MediaType.APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isAccepted())
                .andExpect(MockMvcResultMatchers.jsonPath("$.user").exists());
    }

}




