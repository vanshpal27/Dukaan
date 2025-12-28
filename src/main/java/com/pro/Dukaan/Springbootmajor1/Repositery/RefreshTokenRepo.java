package com.pro.Dukaan.Springbootmajor1.Repositery;

import com.pro.Dukaan.Springbootmajor1.Entity.RefreshToken;
import com.pro.Dukaan.Springbootmajor1.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RefreshTokenRepo extends JpaRepository<RefreshToken,Integer> {

    public Optional<RefreshToken> findByToken(String token);
    public  Optional<RefreshToken> findByUser(User user);

}

