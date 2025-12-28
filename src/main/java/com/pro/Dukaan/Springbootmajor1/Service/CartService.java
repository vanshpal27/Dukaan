package com.pro.Dukaan.Springbootmajor1.Service;

import com.pro.Dukaan.Springbootmajor1.Dto.CartDto;
import com.pro.Dukaan.Springbootmajor1.Extra.ItemRequest;

public interface CartService {

    public CartDto addingCartProductToCart(String userId, ItemRequest itemRequest);
    public  CartDto  removingCartProductFromCart(String userId,int id);
    public void  removeCartProduct(int cartProductId);
    public CartDto removeAllCartProducts(String userId);
    public CartDto  getCart(String userId);

}
