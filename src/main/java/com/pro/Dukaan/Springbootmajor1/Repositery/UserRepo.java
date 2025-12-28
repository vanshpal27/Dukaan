package com.pro.Dukaan.Springbootmajor1.Repositery;

import com.pro.Dukaan.Springbootmajor1.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepo  extends JpaRepository<User,String> {

    public Optional<User> findByEmail(String email);
    public Optional<User> findByName(String name);
}
