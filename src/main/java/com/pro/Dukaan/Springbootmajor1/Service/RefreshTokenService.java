package com.pro.Dukaan.Springbootmajor1.Service;

import com.pro.Dukaan.Springbootmajor1.Dto.RefreshTokenDto;
import com.pro.Dukaan.Springbootmajor1.Dto.UserDto;
import com.pro.Dukaan.Springbootmajor1.Repositery.UserRepo;

public interface RefreshTokenService {

    //create
    public RefreshTokenDto create(String userName);


    //find by token

    public  RefreshTokenDto find(String refreshToken);

    //verify
    public boolean verify(RefreshTokenDto refreshToken);

    public UserDto user(String refreshToken);
}
