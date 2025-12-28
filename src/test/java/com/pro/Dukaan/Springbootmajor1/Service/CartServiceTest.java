package com.pro.Dukaan.Springbootmajor1.Service;


import com.pro.Dukaan.Springbootmajor1.Dto.CartDto;
import com.pro.Dukaan.Springbootmajor1.Entity.Cart;
import com.pro.Dukaan.Springbootmajor1.Entity.CartProduct;
import com.pro.Dukaan.Springbootmajor1.Entity.Product;
import com.pro.Dukaan.Springbootmajor1.Entity.User;
import com.pro.Dukaan.Springbootmajor1.Extra.ItemRequest;
import com.pro.Dukaan.Springbootmajor1.Repositery.CartProductRepo;
import com.pro.Dukaan.Springbootmajor1.Repositery.CartRepo;
import com.pro.Dukaan.Springbootmajor1.Repositery.ProductRepo;
import com.pro.Dukaan.Springbootmajor1.Repositery.UserRepo;
import com.pro.Dukaan.Springbootmajor1.Service.ServiceImplementation.CartServiceImple;
import com.sun.source.tree.ModuleTree;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@SpringBootTest
public class CartServiceTest {

    @MockitoBean
    private ProductRepo productRepo;

    @MockitoBean
    private UserRepo userRepo ;

    @MockitoBean
    private CartRepo cartRepo;

    @MockitoBean
    private CartProductRepo cartProductRepo;

    @Autowired
    private CartServiceImple cartServiceImple;


    User user;
    Product product;
    Cart cart;
    CartProduct cartProduct;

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
        cart = Cart.builder().cartId("qwert").user(user).cartProductList(List.of(cartProduct)).createdAt(new Date()).build();



    }


    @Test
    public  void addingCartProductToCartTest()
    {
        Mockito.when(userRepo.findById(Mockito.anyString())).thenReturn(Optional.of(user));
        Mockito.when(productRepo.findById(Mockito.anyString())).thenReturn(Optional.of(product));
        Mockito.when(cartRepo.save(Mockito.any())).thenReturn(cart);
        ItemRequest itemRequest = ItemRequest.builder().productId("adssd").quantity(2).build();

        CartDto cartDto = cartServiceImple.addingCartProductToCart("qweer",itemRequest);
       // Assertions.assertEquals("qwert",cartDto.getCartId());
        Assertions.assertNotNull(cartDto.getCartProductList());

    }

    @Test
    public  void removingCartProductFromCartTest()
    {
     Mockito.when(userRepo.findById(Mockito.anyString())).thenReturn(Optional.of(user));
     Mockito.when(cartRepo.findByUser(Mockito.any())).thenReturn(Optional.of(cart));
     Mockito.when(cartRepo.save(Mockito.any())).thenReturn(cart);
     CartDto cartDto = cartServiceImple.removingCartProductFromCart("wqe",1);
     Assertions.assertEquals(0,cartDto.getCartProductList().size());
    }

    @Test
    public  void removeAllCartProductTest()
    {
        Mockito.when(userRepo.findById(Mockito.anyString())).thenReturn(Optional.of(user));
        Mockito.when(cartRepo.findByUser(Mockito.any())).thenReturn(Optional.of(cart));
        Mockito.when(cartRepo.save(Mockito.any())).thenReturn(cart);
        CartDto cartDto = cartServiceImple.removeAllCartProducts("sfsf");
        Assertions.assertEquals(0,cartDto.getCartProductList().size());
    }

    @Test
    public  void getCarTest()
    {
        Mockito.when(userRepo.findById(Mockito.anyString())).thenReturn(Optional.of(user));
        Mockito.when(cartRepo.findByUser(user)).thenReturn(Optional.of(cart));
        CartDto cartDto = cartServiceImple.getCart("dsfs");
        Assertions.assertEquals("xy",cartDto.getUser().getName());
    }
}
