package com.pro.Dukaan.Springbootmajor1.Repositery;

import com.pro.Dukaan.Springbootmajor1.Entity.Order;
import com.pro.Dukaan.Springbootmajor1.Entity.User;
import org.apache.logging.log4j.message.StringFormattedMessage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepo extends JpaRepository<Order, String> {

    List<Order>  findByUser(User user);

}
