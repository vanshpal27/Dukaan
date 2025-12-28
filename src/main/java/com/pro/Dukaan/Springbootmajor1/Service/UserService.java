package com.pro.Dukaan.Springbootmajor1.Service;

import com.pro.Dukaan.Springbootmajor1.Dto.UserDto;
import com.pro.Dukaan.Springbootmajor1.Entity.User;
import com.pro.Dukaan.Springbootmajor1.Pagination.PageableResponse;
import org.springframework.data.domain.Page;
import org.springframework.security.core.userdetails.UserDetailsService;

import java.awt.print.Pageable;
import java.util.List;

public interface UserService extends UserDetailsService {

    public UserDto create(UserDto userDto);
    public  UserDto getById(String id);
    public PageableResponse<UserDto> getAll(int pageNumber,int pageSize,String sortBy,String sortDir);
    public  UserDto getByEmail(String id);
    public UserDto update(String id,UserDto userDto);
    public  void delete(String id);



}
