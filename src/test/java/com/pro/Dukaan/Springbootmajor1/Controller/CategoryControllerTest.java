package com.pro.Dukaan.Springbootmajor1.Controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pro.Dukaan.Springbootmajor1.Dto.CategoryDto;
import com.pro.Dukaan.Springbootmajor1.Dto.UserDto;
import com.pro.Dukaan.Springbootmajor1.Entity.Category;
import com.pro.Dukaan.Springbootmajor1.Entity.Product;
import com.pro.Dukaan.Springbootmajor1.Pagination.PageableResponse;
import com.pro.Dukaan.Springbootmajor1.Service.ServiceImplementation.CategoryServiceImple;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import java.util.List;

import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@AutoConfigureMockMvc
@SpringBootTest
public class CategoryControllerTest {
    @Autowired
    private ModelMapper modelMapper;

    @MockitoBean
    private CategoryServiceImple categoryServiceImple;

    @Autowired
    private MockMvc mockMvc;

    private Category category;
    private Product product;

    @BeforeEach
    public void init()
    {
        product = Product.builder().id("qwer").title("soaps").description("goood").build();
        category = Category.builder().title("Soap").description("always good for wash").productList(List.of(product)).build();
    }
    public String convertObjectIntoString(Object object)
    {
        try {
            return  new ObjectMapper().writeValueAsString(object);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    @Test
    public void createTest() throws Exception {
        Mockito.when(categoryServiceImple.create(Mockito.any())).thenReturn(modelMapper.map(category, CategoryDto.class));
        this.mockMvc.perform(MockMvcRequestBuilders.post("/cat")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(convertObjectIntoString(category))
                        .accept(MediaType.APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title").exists());
    }

    @Test
    public void getTest() throws Exception {

        Mockito.when(categoryServiceImple.get(Mockito.anyString())).thenReturn(modelMapper.map(category, CategoryDto.class));
        this.mockMvc.perform(MockMvcRequestBuilders.get("/cat/get/"+"qwerty")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(convertObjectIntoString(category))
                        .accept(MediaType.APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isAccepted())
                .andExpect(jsonPath("$.title").exists());
    }

    @Test
    public  void getAllTest() throws Exception {


        product = Product.builder().id("qwer").title("soaps").description("goood").build();
       Category category1 = Category.builder().title("Soap").description("always good for wash").productList(List.of(product)).build();
       Category category2 = Category.builder().title("egg").description("always good for wash").productList(List.of(product)).build();
       Category category3 = Category.builder().title("Soap").description("always good for wash").productList(List.of(product)).build();
       PageableResponse<CategoryDto> pageableResponse = new PageableResponse<>();
       pageableResponse.setContent(List.of(modelMapper.map(category1,CategoryDto.class),modelMapper.map(category2,CategoryDto.class),modelMapper.map(category3,CategoryDto.class)));
       pageableResponse.setPageSize(5);
       pageableResponse.setTotalPages(100);
       pageableResponse.setPageNumber(4);
       Mockito.when(categoryServiceImple.getAll(5,4,"title","asc")).thenReturn(pageableResponse);
        this.mockMvc.perform(MockMvcRequestBuilders.get("/cat")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(convertObjectIntoString(category))
                        .accept(MediaType.APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isAccepted());

    }

    @Test
     public void updateTest() throws Exception {

        Mockito.when(categoryServiceImple.update(Mockito.anyString(),Mockito.any())).thenReturn(modelMapper.map(category,CategoryDto.class));
        this.mockMvc.perform(MockMvcRequestBuilders.put("/cat/"+ "sdkjnv")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(convertObjectIntoString(category))
                        .accept(MediaType.APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isAccepted())
                .andExpect(jsonPath("$.title").exists());

    }





}

