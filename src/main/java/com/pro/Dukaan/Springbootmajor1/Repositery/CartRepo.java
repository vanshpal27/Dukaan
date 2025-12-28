package com.pro.Dukaan.Springbootmajor1.Repositery;

import com.pro.Dukaan.Springbootmajor1.Entity.Cart;
import com.pro.Dukaan.Springbootmajor1.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CartRepo  extends JpaRepository<Cart,String> {

     public  Optional<Cart> findByUser(User user);
}
