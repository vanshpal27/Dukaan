package com.pro.Dukaan.Springbootmajor1.Controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.api.client.json.Json;
import com.pro.Dukaan.Springbootmajor1.Dto.CategoryDto;
import com.pro.Dukaan.Springbootmajor1.Dto.UserDto;
import com.pro.Dukaan.Springbootmajor1.Entity.Role;
import com.pro.Dukaan.Springbootmajor1.Entity.User;
import com.pro.Dukaan.Springbootmajor1.Pagination.PageableResponse;
import com.pro.Dukaan.Springbootmajor1.Service.ServiceImplementation.UserServiceImple;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.security.core.parameters.P;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.assertj.MockMvcTester;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import java.util.List;

import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class UserControllerTest {

    @MockitoBean
    private UserServiceImple userServiceImple;

   private User user;
   private Role role;

   @Autowired
   private ModelMapper modelMapper;
    @Autowired
    private MockMvc mockMvc;

    @BeforeEach
    public void init()
    {
        role = Role.builder().id("abc").role("ROlE_NOMRAL").build();
        user  = User.builder().name("vansh").email("vansh").password("sdfkm0").roleList(List.of(role)).build();

    }

    @Test
    public  void  createTest() throws Exception {
        Mockito.when(userServiceImple.create(Mockito.any())).thenReturn(modelMapper.map(user, UserDto.class));

        this.mockMvc.perform(MockMvcRequestBuilders.post("/user")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(convertUserObjectToString(user))
                        .accept(MediaType.APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").exists());
    }




    @Test
    public  void updateTest() throws Exception {

        Mockito.when(userServiceImple.update(Mockito.anyString(),Mockito.any())).thenReturn(modelMapper.map(user,UserDto.class));
        String userId = "ldsjgn";

        this.mockMvc.perform(MockMvcRequestBuilders.put("/user/"+userId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(convertUserObjectToString(user))
                        .accept(MediaType.APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").exists());
    }

    @Test
    public void getAll() throws Exception {
        User user1  = User.builder().name("vanshh").email("vansh").password("sdfkm0").roleList(List.of(role)).build();
       User user2  = User.builder().name("vanshhh").email("vansh").password("sdfkm0").roleList(List.of(role)).build();
       User  user3  = User.builder().name("vanshhhh").email("vansh").password("sdfkm0").roleList(List.of(role)).build();
        PageableResponse<UserDto> pageable = new PageableResponse<>();
        pageable.setContent(List.of(modelMapper.map(user1, UserDto.class),modelMapper.map(user2, UserDto.class),modelMapper.map(user3, UserDto.class)));
        pageable.setTotalPages(100);
        pageable.setPageNumber(19);
        pageable.setPageSize(5);
       Mockito.when(userServiceImple.getAll(Mockito.anyInt(),Mockito.anyInt(),Mockito.anyString(),Mockito.anyString())).thenReturn(pageable);

        this.mockMvc.perform(MockMvcRequestBuilders.get("/user")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(convertUserObjectToString(user))
                        .accept(MediaType.APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isOk());



    }
    @Test
    public void getTest() throws Exception {
        Mockito.when(userServiceImple.getById(Mockito.anyString())).thenReturn(modelMapper.map(user, UserDto.class));
        this.mockMvc.perform(MockMvcRequestBuilders.get("/user/"+"qwerty")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(convertUserObjectToString(user))
                        .accept(MediaType.APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isAccepted())
                .andExpect(jsonPath("$.name").exists());
    }




    private String convertUserObjectToString(Object user) {
        try {
         return  new ObjectMapper().writeValueAsString(user);
        }
        catch (Exception e)
        {
            e.printStackTrace();
            return null;
        }
    }
}
