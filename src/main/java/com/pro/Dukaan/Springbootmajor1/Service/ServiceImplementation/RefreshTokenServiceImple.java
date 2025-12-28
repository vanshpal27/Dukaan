package com.pro.Dukaan.Springbootmajor1.Service.ServiceImplementation;

import com.pro.Dukaan.Springbootmajor1.Dto.RefreshTokenDto;
import com.pro.Dukaan.Springbootmajor1.Dto.UserDto;
import com.pro.Dukaan.Springbootmajor1.Entity.RefreshToken;
import com.pro.Dukaan.Springbootmajor1.Entity.User;
import com.pro.Dukaan.Springbootmajor1.Exception.ResourceNotFound;
import com.pro.Dukaan.Springbootmajor1.Repositery.RefreshTokenRepo;
import com.pro.Dukaan.Springbootmajor1.Repositery.UserRepo;
import com.pro.Dukaan.Springbootmajor1.Service.RefreshTokenService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;
@Service
public class RefreshTokenServiceImple implements RefreshTokenService {

    @Autowired
    private  UserRepo userRepo;

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private RefreshTokenRepo refreshTokenRepo;
    @Override
    public RefreshTokenDto create(String userName) {
        User user = userRepo.findByEmail(userName).orElseThrow(()->new ResourceNotFound());

        RefreshToken refreshToken = refreshTokenRepo.findByUser(user).orElse(null);
        if(refreshToken==null) {
            refreshToken =  RefreshToken.builder().user(user).token(UUID.randomUUID().toString()).expiryDate(Instant.now().plusSeconds(5 * 24 * 60 * 60)).build();
        }
        else {
            refreshToken.setToken(UUID.randomUUID().toString());
            refreshToken.setExpiryDate(Instant.now().plusSeconds(5 * 24 * 60 * 60));
        }
        return  modelMapper.map(refreshTokenRepo.save(refreshToken),RefreshTokenDto.class);
    }

    @Override
    public RefreshTokenDto find(String token) {
        return  modelMapper.map(refreshTokenRepo.findByToken(token).orElseThrow(()->new ResourceNotFound()),RefreshTokenDto.class);
    }

    @Override
    public boolean verify(RefreshTokenDto token) {
        if(token.getExpiryDate().compareTo(Instant.now())<0)
        {
            refreshTokenRepo.deleteById(token.getId());
            return false;
        }
        else {

            return true;
        }
    }

    @Override
    public UserDto user(String refreshToken) {
        RefreshToken refreshToken1  = refreshTokenRepo.findByToken(refreshToken).orElseThrow(()-> new ResourceNotFound());
        User user1 =  refreshToken1.getUser();
        return  modelMapper.map(user1,UserDto.class);
    }
}
