package com.pro.Dukaan.Springbootmajor1.Service;


import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.pro.Dukaan.Springbootmajor1.Dto.CategoryDto;
import com.pro.Dukaan.Springbootmajor1.Dto.UserDto;
import com.pro.Dukaan.Springbootmajor1.Entity.Category;
import com.pro.Dukaan.Springbootmajor1.Entity.User;
import com.pro.Dukaan.Springbootmajor1.Pagination.PageableResponse;
import com.pro.Dukaan.Springbootmajor1.Repositery.CategoryRepo;
import com.pro.Dukaan.Springbootmajor1.Service.ServiceImplementation.CategoryServiceImple;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.aggregator.AggregateWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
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
public class CategoryServiceTest {

   @Autowired
   private ModelMapper modelMapper;

   @Autowired
   private CategoryServiceImple categoryServiceImple;
//   @MockitoBean
//   private CategoryServiceImple categoryServiceImple1;


   @MockitoBean
   private CategoryRepo categoryRepo;

   Category category = null;

   @BeforeEach
   public void init()
   {
 category = Category.builder().title("Egg").description("healthy for eating").Id("1234").build();
   }
   @Test
   public  void create()
   {
       Mockito.when(categoryRepo.save(Mockito.any())).thenReturn(category);

       CategoryDto categoryDto = categoryServiceImple.create(modelMapper.map(category, CategoryDto.class));
       Assertions.assertEquals("Egg",categoryDto.getTitle());
   }

   @Test
   public void updateTest()
   {
        Category category1  = Category.builder().title("Soap").description("Sfdsf").build();
       Mockito.when(categoryRepo.findById(Mockito.any())).thenReturn(Optional.of(category));
       Mockito.when(categoryRepo.save(Mockito.any())).thenReturn(category);

       CategoryDto categoryDto = categoryServiceImple.update("dfsfs",modelMapper.map(category1,CategoryDto.class));
       Assertions.assertEquals("Soap",categoryDto.getTitle());
   }


   @Test
    public void delete()
   {

       String id = "fdjsngjsdng";
       Mockito.when(categoryRepo.findById(id)).thenReturn(Optional.of(category));
       categoryServiceImple.delete(id);
//       Mockito.verify(categoryServiceImple1,Mockito.times(1)).delete(id);

   }

   @Test
   public void getAll()
   {
       Category category1 =  Category.builder().title("Soap").description("healthy for eating").build();
       Category category2 =  Category.builder().title("Oil").description("healthy for eating").build();
       Page<Category> page = new  PageImpl<>(List.of(category,category1,category2));
       Mockito.when(categoryRepo.findAll((Pageable) Mockito.any())).thenReturn(page);
       PageableResponse<CategoryDto> pageableResponse= categoryServiceImple.getAll(3,3,"title","asc");
       Assertions.assertEquals(3,pageableResponse.getContent().size());


   }

   @Test
    public  void get()
   {
       Mockito.when(categoryRepo.findById(Mockito.anyString())).thenReturn(Optional.of(category));
       CategoryDto categoryDto = categoryServiceImple.get("kdfkmf");
       Assertions.assertEquals("Egg",categoryDto.getTitle());
   }





}
