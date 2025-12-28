package com.pro.Dukaan.Springbootmajor1.Controller;

import com.pro.Dukaan.Springbootmajor1.Dto.CartDto;
import com.pro.Dukaan.Springbootmajor1.Entity.Cart;
import com.pro.Dukaan.Springbootmajor1.Entity.CartProduct;
import com.pro.Dukaan.Springbootmajor1.Extra.ItemRequest;
import com.pro.Dukaan.Springbootmajor1.Service.ServiceImplementation.CartServiceImple;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/cart")
@RestController
@SecurityRequirement(name = "bearerScheme")
@Tag(name = "CartController",description = "API's for cart operation")
public class CartController {

    @Autowired
    private CartServiceImple cartServiceImple;

    @PostMapping("/{id}")
    @Operation(summary = "Create category",description = "API for get all category")
    public ResponseEntity<CartDto>  create(@PathVariable String id, @RequestBody ItemRequest itemRequest)
    {
        return new ResponseEntity<>(cartServiceImple.addingCartProductToCart(id,itemRequest), HttpStatus.CREATED);
    }

    @DeleteMapping("/user/{userId}/{id}")
    @Operation(summary = "Delete cartPro from cart",description = "API for deleting cartPro from cart")
    public  ResponseEntity<CartDto> deleteCartProFromCart(@PathVariable String userId,@PathVariable int cartProId)
    {
        return  new ResponseEntity<>(cartServiceImple.removingCartProductFromCart(userId,cartProId),HttpStatus.ACCEPTED);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete cartPro",description = "API for deleting  cartPro")
    public  ResponseEntity<String> deleteCartPro(@PathVariable int cartProId)
    {
        cartServiceImple.removeCartProduct(cartProId);
        return  new ResponseEntity<>("Successfully Deleted!!",HttpStatus.ACCEPTED);
    }

    @DeleteMapping("/All/{id}")
    @Operation(summary = "Delete all cartPro",description = "API for deleting all cartPro")
    public  ResponseEntity<CartDto> deleteAllCartPro(@PathVariable String userId)
    {
        return  new ResponseEntity<>(cartServiceImple.removeAllCartProducts(userId),HttpStatus.ACCEPTED);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get cartPro",description = "API for getting cartPro")
    public ResponseEntity<CartDto> get(@PathVariable String id)
    {
        return  new ResponseEntity<>(cartServiceImple.getCart(id),HttpStatus.ACCEPTED);
    }
}
