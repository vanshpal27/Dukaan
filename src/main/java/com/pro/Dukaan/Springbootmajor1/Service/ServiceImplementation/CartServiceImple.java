package com.pro.Dukaan.Springbootmajor1.Service.ServiceImplementation;

import com.pro.Dukaan.Springbootmajor1.Dto.CartDto;
import com.pro.Dukaan.Springbootmajor1.Dto.UserDto;
import com.pro.Dukaan.Springbootmajor1.Entity.Cart;
import com.pro.Dukaan.Springbootmajor1.Entity.CartProduct;
import com.pro.Dukaan.Springbootmajor1.Entity.Product;
import com.pro.Dukaan.Springbootmajor1.Entity.User;
import com.pro.Dukaan.Springbootmajor1.Exception.BadRequestException;
import com.pro.Dukaan.Springbootmajor1.Exception.ResourceNotFound;
import com.pro.Dukaan.Springbootmajor1.Extra.ItemRequest;
import com.pro.Dukaan.Springbootmajor1.Repositery.CartProductRepo;
import com.pro.Dukaan.Springbootmajor1.Repositery.CartRepo;
import com.pro.Dukaan.Springbootmajor1.Repositery.ProductRepo;
import com.pro.Dukaan.Springbootmajor1.Repositery.UserRepo;
import com.pro.Dukaan.Springbootmajor1.Service.CartService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

@Service
public class CartServiceImple implements CartService {

    @Autowired
    private ProductRepo productRepo;

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private CartRepo cartRepo;

    @Autowired
    private CartProductRepo cartProductRepo;

    @Autowired
    ModelMapper mapper;
    @Override
    public CartDto addingCartProductToCart(String userId, ItemRequest itemRequest) {
        int quantity = itemRequest.getQuantity();
        String productId = itemRequest.getProductId();

        if (quantity <= 0) {
            throw new BadRequestException("Requested quantity is not valid !!");
        }

        //fetch the product
        Product product = productRepo.findById(productId).orElseThrow(() -> new ResourceNotFound("Product not found in database !!"));
        //fetch the user from db
        User user = userRepo.findById(userId).orElseThrow(() -> new ResourceNotFound("user not found in database!!"));

        Cart cart = null;
        try {
            cart = cartRepo.findByUser(user).get();
        } catch (NoSuchElementException e) {
             cart = new Cart();
            cart.setCartId(UUID.randomUUID().toString());
            cart.setCreatedAt(new Date());
        }

        //perform cart operations
        //if cart items already present; then update
        AtomicReference<Boolean> updated = new AtomicReference<>(false);
        List<CartProduct> items = cart.getCartProductList();
        items = items.stream().map(item -> {

            if (item.getProduct().getId().equals(productId)) {
                //item already present in cart
                item.setQuantity(quantity);
                item.setTotalPrice(quantity * product.getSP());
                updated.set(true);
            }
            return item;
        }).collect(Collectors.toList());

//        cart.setItems(updatedItems);

        //create items
        if (!updated.get()) {
            CartProduct cartItem = CartProduct.builder()
                    .quantity(quantity)
                    .totalPrice(quantity * product.getSP())
                    .cart(cart)
                    .product(product)
                    .build();
            cart.getCartProductList().add(cartItem);
        }


        cart.setUser(user);
        Cart updatedCart = cartRepo.save(cart);
        return mapper.map(updatedCart, CartDto.class);


    }

    @Override
    public CartDto removingCartProductFromCart(String userId, int id) {
//        User user = userRepo.findById(userId).orElseThrow(()-> new ResourceNotFound());
//        Cart cart = cartRepo.findByUser(user).orElseThrow(()-> new ResourceNotFound());
//        List<CartProduct> list =new ArrayList<>( cart.getCartProductList());
//        list.stream().map(lists->{
//            if(lists.getCartProductId()==id)
//            {
//                list.remove(lists);
//
//            }
//            return lists;
//        }).collect(Collectors.toList());
//        return   mapper.map(cartRepo.save(cart), CartDto.class);
    User user = userRepo.findById(userId)
            .orElseThrow(() -> new ResourceNotFound());

    Cart cart = cartRepo.findByUser(user)
            .orElseThrow(() -> new ResourceNotFound());

    // Make sure to copy into a mutable list
    List<CartProduct> list = new ArrayList<>(cart.getCartProductList());

    // Remove the item safely
    list.removeIf(lists -> lists.getCartProductId() == id);

    // Update the cart with the new list
    cart.setCartProductList(list);

    // Save and return DTO
    return mapper.map(cartRepo.save(cart), CartDto.class);
    }


    @Override
    public void removeCartProduct(int cartProductId) {
         cartProductRepo.deleteById(cartProductId);
    }

    @Override
    public CartDto removeAllCartProducts(String userId) {
        User user = userRepo.findById(userId).orElseThrow(()-> new ResourceNotFound());
        Cart cart = cartRepo.findByUser(user).orElseThrow(()-> new ResourceNotFound());
        cart.setCartProductList(new ArrayList<>());
        return mapper.map(cartRepo.save(cart), CartDto.class);

    }

    @Override
    public CartDto getCart(String userId) {
        User user = userRepo.findById(userId).orElseThrow(()-> new ResourceNotFound());
        Cart cart = cartRepo.findByUser(user).orElseThrow(()-> new ResourceNotFound());
        return  mapper.map(cart,CartDto.class);
    }
}
