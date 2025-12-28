package com.pro.Dukaan.Springbootmajor1.Service;

import com.pro.Dukaan.Springbootmajor1.Dto.ProductDto;
import com.pro.Dukaan.Springbootmajor1.Pagination.PageableResponse;
import org.springframework.stereotype.Service;

@Service
public interface ProductService {

    public ProductDto create(ProductDto productDto);
    public  ProductDto get(String id);
    public PageableResponse<ProductDto> getAll(int pageNumber,int pageSize,String sortBy,String Dir);
    public ProductDto update(String id,ProductDto productDto);
    public  void  delete(String id);
    public ProductDto createWithCategory(ProductDto productDto,String categoryId);
    public ProductDto updateWithCategory(String productId,String categoryId);
    public PageableResponse<ProductDto> getAllProOfCat(String categoryId, int pageNumber,int pageSize);
}
