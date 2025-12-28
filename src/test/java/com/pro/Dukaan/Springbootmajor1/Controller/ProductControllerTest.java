package com.pro.Dukaan.Springbootmajor1.Controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pro.Dukaan.Springbootmajor1.Dto.ProductDto;
import com.pro.Dukaan.Springbootmajor1.Entity.Category;
import com.pro.Dukaan.Springbootmajor1.Entity.Product;
import com.pro.Dukaan.Springbootmajor1.Pagination.PageableResponse;
import com.pro.Dukaan.Springbootmajor1.Service.ServiceImplementation.ProductServiceImple;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultMatcher;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import java.util.List;

import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class ProductControllerTest {

    @Autowired
    MockMvc mockMvc;

    @Autowired
    ProductController productController;

    @MockitoBean
    ProductServiceImple productServiceImple;

    @Autowired
    ModelMapper modelMapper;

    Product product;
    Category category;

    @BeforeEach
    public  void init()
    {
        category = Category.builder().title("Soaps").Id("123").description("Different variety of soaps").build();
        product = Product.builder().title("Soap").description("Herbal soap for bodywash").build();
    }

    public String convertObjectIntoString(Object object)
    {
        try
        {
            return new ObjectMapper().writeValueAsString(object);
        }
        catch (Exception ex)
        {
            ex.printStackTrace();
            return null;
        }
    }

    @Test
    public  void createTest() throws Exception {
        Mockito.when(productServiceImple.create(Mockito.any())).thenReturn(modelMapper.map(product, ProductDto.class));
        this.mockMvc.perform(MockMvcRequestBuilders.post("/pro")
                .contentType(MediaType.APPLICATION_JSON)
                .content(convertObjectIntoString(product))
                .accept(MediaType.APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title").exists());
    }

    @Test
    public  void getTest() throws Exception {
        Product product1 = Product.builder().id("abc").title("Soap").description("Herbal soap for bodywash").build();
        Mockito.when(productServiceImple.get(Mockito.anyString())).thenReturn(modelMapper.map(product1,ProductDto.class));
        this.mockMvc.perform(MockMvcRequestBuilders.get("/pro/"+"qwerty")
                .contentType(MediaType.APPLICATION_JSON)
                .content(convertObjectIntoString(product))
                .accept(MediaType.APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isAccepted())
                .andExpect(jsonPath("$.title").exists());
    }

    @Test
    public void getAllTest() throws Exception {
       Category category = Category.builder().title("Soaps").Id("123").description("Different variety of soaps").build();
       Product product3 = Product.builder().title("Soap").description("Herbal soap for bodywash").category(category).build();
        Product product1 = Product.builder().title("Cake").description("Herbal soap for bodywash").category(category).build();
        Product product2 = Product.builder().title("ice").description("Herbal soap for bodywash").category(category).build();
        PageableResponse<ProductDto> pageableResponse = new PageableResponse<>();
        pageableResponse.setPageSize(5);
        pageableResponse.setPageSize(4);
        pageableResponse.setContent(List.of(modelMapper.map(product1,ProductDto.class),modelMapper.map(product1,ProductDto.class),modelMapper.map(product1,ProductDto.class)));
        pageableResponse.setTotalElement(10);
        Mockito.when(productServiceImple.getAll(Mockito.anyInt(),Mockito.anyInt(),Mockito.anyString(),Mockito.anyString())).thenReturn(pageableResponse);
        this.mockMvc.perform(MockMvcRequestBuilders.get("/pro")
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isAccepted());
    }

    @Test
    public void putTest() throws Exception {
        Product product1 = Product.builder().title("Cake").id("123").description("Herbal soap for bodywash").category(category).build();
        Mockito.when(productServiceImple.update(Mockito.anyString(),Mockito.any())).thenReturn(modelMapper.map(product1,ProductDto.class));
        this.mockMvc.perform(MockMvcRequestBuilders.put("/pro/"+"qwerty").contentType(MediaType.APPLICATION_JSON)
                        .content(convertObjectIntoString(product1))
                        .accept(MediaType.APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isAccepted())
                .andExpect(jsonPath("$.title").exists());

    }

    @Test
    public  void createWithCategoryTest() throws Exception {
        Mockito.when(productServiceImple.createWithCategory(Mockito.any(), Mockito.anyString())).thenReturn(modelMapper.map(product, ProductDto.class));
        this.mockMvc.perform(MockMvcRequestBuilders.post("/pro/cat/" + "qwerty").contentType(MediaType.APPLICATION_JSON)
                        .content(convertObjectIntoString(product))
                        .accept(MediaType.APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isAccepted())
                .andExpect(jsonPath("$.title").exists());
    }

    @Test
    public void updateCrateTest() throws Exception {
        Mockito.when(productServiceImple.updateWithCategory(Mockito.anyString(),Mockito.anyString())).thenReturn(modelMapper.map(product,ProductDto.class));
        this.mockMvc.perform(MockMvcRequestBuilders.put("/pro/cat/"+"qwerty/"+"qwert").contentType(MediaType.APPLICATION_JSON)
                        .content(convertObjectIntoString(product))
                        .accept(MediaType.APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isAccepted())
                .andExpect(jsonPath("$.title").exists());
    }

    @Test
    public void getAllProductTest() throws Exception {
        Category category = Category.builder().title("Soaps").Id("123").description("Different variety of soaps").build();
        Product product3 = Product.builder().title("Soap").description("Herbal soap for bodywash").category(category).build();
        Product product1 = Product.builder().title("Cake").description("Herbal soap for bodywash").category(category).build();
        Product product2 = Product.builder().title("ice").description("Herbal soap for bodywash").category(category).build();
        PageableResponse<ProductDto> pageableResponse = new PageableResponse<>();
        pageableResponse.setPageSize(5);
        pageableResponse.setPageSize(4);
        pageableResponse.setContent(List.of(modelMapper.map(product1,ProductDto.class),modelMapper.map(product2,ProductDto.class),modelMapper.map(product3,ProductDto.class)));
        Mockito.when(productServiceImple.getAllProOfCat(Mockito.anyString(),Mockito.anyInt(),Mockito.anyInt())).thenReturn(pageableResponse);
        this.mockMvc.perform(MockMvcRequestBuilders.get("/pro/prolist"+"/123")
                        .contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isAccepted());
    }
}
