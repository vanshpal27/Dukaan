package com.pro.Dukaan.Springbootmajor1.Service;

import com.fasterxml.jackson.core.util.RecyclerPool;
import com.pro.Dukaan.Springbootmajor1.Dto.ProductDto;
import com.pro.Dukaan.Springbootmajor1.Dto.UserDto;
import com.pro.Dukaan.Springbootmajor1.Entity.Category;
import com.pro.Dukaan.Springbootmajor1.Entity.Product;
import com.pro.Dukaan.Springbootmajor1.Pagination.PageableResponse;
import com.pro.Dukaan.Springbootmajor1.Repositery.CategoryRepo;
import com.pro.Dukaan.Springbootmajor1.Repositery.ProductRepo;
import com.pro.Dukaan.Springbootmajor1.Service.ServiceImplementation.CategoryServiceImple;
import com.pro.Dukaan.Springbootmajor1.Service.ServiceImplementation.ProductServiceImple;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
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
public class ProductServiceTest {

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private ProductServiceImple productServiceImple;

    @MockitoBean
    private CategoryRepo categoryRepo;

    @MockitoBean
    private ProductRepo productRepo;

     Product product;
    private Category category;

    @BeforeEach
    public  void init()
    {
        category = Category.builder().title("Soaps").Id("123").description("Different variety of soaps").build();
        product = Product.builder().title("Soap").description("Herbal soap for bodywash").build();
    }

    @Test
    public  void createTest()
    {
        Mockito.when(productRepo.save(Mockito.any())).thenReturn(product);
        ProductDto productDto = productServiceImple.create(modelMapper.map(product, ProductDto.class));
        Assertions.assertEquals("Soap",productDto.getTitle());
    }

    @Test
    public void getTest()
    {
        Mockito.when(productRepo.findById(Mockito.anyString())).thenReturn(Optional.of(product));
        ProductDto productDto = productServiceImple.get("dmkdd");
        Assertions.assertEquals("Soap",productDto.getTitle());
    }

    @Test
    public  void  updateTest()
    {
       Product product1 = Product.builder().title("cake").description("Herbal soap for bodywash").category(category).build();
       Mockito.when(productRepo.findById(Mockito.anyString())).thenReturn(Optional.of(product));
       Mockito.when(productRepo.save(Mockito.any())).thenReturn(product);
       ProductDto productDto = productServiceImple.update("qwe",modelMapper.map(product1,ProductDto.class));
       Assertions.assertEquals("cake",product1.getTitle());

    }

    @Test
    public  void deleteTest()
    {
        Product product = Product.builder().title("Soap").id("abc").description("Herbal soap for bodywash").category(category).build();
        Mockito.when(productRepo.findById(Mockito.anyString())).thenReturn(Optional.of(product));
        productServiceImple.delete(product.getId());
        Mockito.verify(productServiceImple,Mockito.times(1)).delete(product.getId());
    }

    @Test
    public  void getAll()
    {
        Product product1 = Product.builder().title("Soap").id("a").description("Herbal soap for bodywash").category(category).build();
        Product product2 = Product.builder().title("Soap").id("ab").description("Herbal soap for bodywash").category(category).build();
        Page<Product> page = new PageImpl<>(List.of(product1,product2));
        Mockito.when(productRepo.findAll((Pageable) Mockito.any())).thenReturn(page);
        PageableResponse<ProductDto> allUser = productServiceImple.getAll(2,2,"title","asc");
        Assertions.assertNotNull(allUser);
    }

    @Test
    public  void createWithCategoryTest()
    {

       Mockito.when(productRepo.save(Mockito.any())).thenReturn(product);
       Mockito.when(categoryRepo.findById(Mockito.anyString())).thenReturn(Optional.of(category));
       ProductDto productDto = productServiceImple.createWithCategory(modelMapper.map(product,ProductDto.class),"123");
       Assertions.assertEquals("Soap",productDto.getTitle());
    }

    @Test
    public void updateWithCategoryTest()
    {
        Category category1 = Category.builder().Id("abcc").title("MilkyBar").build();
        Mockito.when(productRepo.findById(Mockito.anyString())).thenReturn(Optional.of(product));
        Mockito.when(categoryRepo.findById(Mockito.anyString())).thenReturn(Optional.of(category1));
        Mockito.when(productRepo.save(Mockito.any())).thenReturn(product);
        ProductDto productDto = productServiceImple.updateWithCategory("abc","abcc");
        Assertions.assertEquals("MilkyBar",productDto.getCategory().getTitle());

    }

    @Test
    public void getAllProofCart()
    {

        Product product1 = Product.builder().title("Soap").id("a").description("Herbal soap for bodywash").category(category).build();
        Product product2 = Product.builder().title("Soap").id("ab").description("Herbal soap for bodywash").category(category).build();
        Page<Product> page = new PageImpl<>(List.of(product1,product2));
        Mockito.when(categoryRepo.findById(Mockito.anyString())).thenReturn(Optional.of(category));
        Mockito.when(productRepo.findByCategory(Mockito.any(),(Pageable) Mockito.any())).thenReturn(page);
        PageableResponse<ProductDto> pageableResponse = productServiceImple.getAllProOfCat("qwerty",3,3);
        Assertions.assertEquals(2,pageableResponse.getContent().size());

    }
}
