package com.pro.Dukaan.Springbootmajor1.Service.ServiceImplementation;

import com.pro.Dukaan.Springbootmajor1.Dto.ProductDto;
import com.pro.Dukaan.Springbootmajor1.Entity.Category;
import com.pro.Dukaan.Springbootmajor1.Entity.Product;
import com.pro.Dukaan.Springbootmajor1.Exception.ResourceNotFound;
import com.pro.Dukaan.Springbootmajor1.Pagination.PageableResponse;
import com.pro.Dukaan.Springbootmajor1.Repositery.CategoryRepo;
import com.pro.Dukaan.Springbootmajor1.Repositery.ProductRepo;
import com.pro.Dukaan.Springbootmajor1.Service.ProductService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class ProductServiceImple implements ProductService {
    @Autowired
    private ModelMapper modelMapper;


    @Autowired
    private ProductRepo productRepo;

    @Autowired
    private CategoryRepo categoryRepo;

    @Value("${product.image.path}")
    private String path;


    @Override
    public ProductDto create(ProductDto productDto) {
        String UUID = java.util.UUID.randomUUID().toString();
        productDto.setId(UUID);
        return modelMapper.map(productRepo.save(modelMapper.map(productDto, Product.class)), ProductDto.class);
    }

    @Override
    public ProductDto get(String id) {
        return modelMapper.map(productRepo.findById(id).orElseThrow(() -> new ResourceNotFound()), ProductDto.class);
    }

    @Override
    public PageableResponse<ProductDto> getAll(int pageNumber, int pageSize, String sortBy, String Dir) {
        Sort sort = (Dir.equalsIgnoreCase("desc")) ? (Sort.by(sortBy).descending()) : (Sort.by(sortBy).ascending());
        Pageable pageable = PageRequest.of(pageNumber, pageSize, sort);
        Page<Product> page = productRepo.findAll(pageable);
        List<Product> list = page.getContent();
        List<ProductDto> list1 = list.stream().map(product -> modelMapper.map(product, ProductDto.class)).collect(Collectors.toList());
        PageableResponse<ProductDto> pageableResponse = new PageableResponse<>();
        pageableResponse.setTotalPages(page.getTotalPages());
        pageableResponse.setPageSize(page.getSize());
        pageableResponse.setTotalElement(page.getTotalElements());
        pageableResponse.setContent(list1);
        pageableResponse.setPageNumber(page.getNumber());
        return pageableResponse;

    }

    @Override
    public ProductDto update(String id, ProductDto productDto) {
        Product product = productRepo.findById(id).orElseThrow(() -> new ResourceNotFound());
        product.setSP(product.getSP());
        product.setDescription(productDto.getDescription());
        product.setImage(productDto.getImage());
        product.setMRP(productDto.getMRP());
        product.setQuantity(product.getQuantity());
        product.setAddedDate(product.getAddedDate());
        product.setTitle(productDto.getTitle());
        product.setInStock(product.isInStock());
        productRepo.save(product);
        return modelMapper.map(product, ProductDto.class);
    }

    @Override
    public void delete(String id) {
        Product product = productRepo.findById(id).orElseThrow(() -> new ResourceNotFound());
        productRepo.deleteById(id);
        try {
            String oringinalPath = path + product.getImage();
            Path path1 = Path.of(oringinalPath);
            Files.delete(path1);


        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    @Override
    public ProductDto createWithCategory(ProductDto productDto, String categoryId) {

        Category category = categoryRepo.findById(categoryId).orElseThrow(() -> new ResourceNotFound());
        Product product = modelMapper.map(productDto, Product.class);
        product.setCategory(category);
        product.setId(UUID.randomUUID().toString());
        product.setAddedDate(new Date());
        return modelMapper.map(productRepo.save(product), ProductDto.class);
    }

    @Override
    public ProductDto updateWithCategory(String productId, String categoryId) {
        Category category = categoryRepo.findById(categoryId).orElseThrow(() -> new ResourceNotFound());
        Product product = productRepo.findById(productId).orElseThrow(() -> new ResourceNotFound());
        product.setCategory(category);
        System.out.println(product.getCategory());
        return modelMapper.map(productRepo.save(product), ProductDto.class);

    }

    @Override
    public PageableResponse<ProductDto> getAllProOfCat(String categoryId, int pageNumber,int pageSize) {
        Category category = categoryRepo.findById(categoryId).orElseThrow(() -> new ResourceNotFound());
        Pageable pageable = PageRequest.of(pageNumber,pageSize);
        Page<Product> page = productRepo.findByCategory(category,pageable);
        List<Product> list = page.getContent();
        List<ProductDto> list1 = list.stream().map(proo -> modelMapper.map(proo, ProductDto.class)).collect(Collectors.toList());
        PageableResponse<ProductDto> pageableResponse = new PageableResponse<>();
        pageableResponse.setContent(list1);
        pageableResponse.setTotalPages(page.getTotalPages());
        pageableResponse.setPageSize(page.getSize());
        pageableResponse.setTotalElement(page.getTotalElements());
        pageableResponse.setPageNumber(page.getNumber());
        return pageableResponse;
    }
}

