package com.pro.Dukaan.Springbootmajor1.Service;


import com.pro.Dukaan.Springbootmajor1.Dto.UserDto;
import com.pro.Dukaan.Springbootmajor1.Entity.Role;
import com.pro.Dukaan.Springbootmajor1.Entity.User;
import com.pro.Dukaan.Springbootmajor1.Pagination.PageableResponse;
import com.pro.Dukaan.Springbootmajor1.Repositery.RoleRepo;
import com.pro.Dukaan.Springbootmajor1.Repositery.UserRepo;
import com.pro.Dukaan.Springbootmajor1.Service.ServiceImplementation.UserServiceImple;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.mockito.Mockito;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.util.List;
import java.util.Optional;

@SpringBootTest
public class UserServiceTest {


    @MockitoBean
    private UserRepo userRepo;

    @MockitoBean
    private RoleRepo roleRepo;

    @Autowired
    ModelMapper modelMapper;

    @Autowired
    UserServiceImple userServiceImple;

    User user;
    Role role;

     @BeforeEach
     public void init()
    {
        role = Role.builder().id("abc").role("ROlE_NOMRAL").build();
        user  = User.builder().name("vansh").email("vansh").password("sdfkm0").roleList(List.of(role)).build();

    }

    @Test
    public void createTest()
    {
        Mockito.when(userRepo.save(Mockito.any())).thenReturn(user);
        Mockito.when(roleRepo.findById(Mockito.anyString())).thenReturn(Optional.of(role));
        UserDto user1 = userServiceImple.create(modelMapper.map(user, UserDto.class));
//        System.out.println(user1.getName());
        Assertions.assertNotNull(user1);
        Assertions.assertEquals("vansh", user1.getName());
    }

    @Test
    public void updateTest(){
         String userId  = "jsdbfhsdb";
         UserDto userDto = UserDto.builder().name("Vansh").email("Vansh").build();

         Mockito.when(userRepo.findById(Mockito.anyString())).thenReturn(Optional.of(user));
         Mockito.when(userRepo.save(Mockito.any())).thenReturn(user);
         UserDto ansUser = userServiceImple.update(userId,userDto);
         System.out.println(user.getName());
         Assertions.assertEquals("Vansh",ansUser.getName());

    }

    @Test
    public  void deleteTest()
    {
        String id = "fdjsngjsdng";
        Mockito.when(userRepo.findById(id)).thenReturn(Optional.of(user));
        userServiceImple.delete(id);
        Mockito.verify(userServiceImple,Mockito.times(1)).delete(id);

    }

    @Test
    public void getAllTest()
    {
        User user2  = User.builder().name("d").email("vansh").password("sdfkm0").roleList(List.of(role)).build();
        User user3  = User.builder().name("t").email("vansh").password("sdfkm0").roleList(List.of(role)).build();
        Page<User> page = new PageImpl<>(List.of(user,user2,user3));
        Mockito.when(userRepo.findAll((Pageable) Mockito.any())).thenReturn(page);
        PageableResponse<UserDto> allUser = userServiceImple.getAll(2,2,"name","asc");
        Assertions.assertEquals(3,allUser.getContent().size());

    }

    @Test
    public  void getByIdTest()
    {
        String  id = "sjkfnjsnf";
        Mockito.when(userRepo.findById(id)).thenReturn(Optional.of(user));
        UserDto user = userServiceImple.getById(id);
        Assertions.assertEquals("vansh",user.getName());
    }

    @Test
    public  void getByEmailTest()
    {
        String email  = "vansh";
        Mockito.when(userRepo.findByEmail("vansh")).thenReturn(Optional.of(user));
        UserDto userr = userServiceImple.getByEmail(email);
        Assertions.assertEquals(email,userr.getEmail());
    }





}
