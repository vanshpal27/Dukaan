package com.pro.Dukaan.Springbootmajor1.Service;

import com.pro.Dukaan.Springbootmajor1.Dto.CategoryDto;
import com.pro.Dukaan.Springbootmajor1.Pagination.PageableResponse;

public interface CategoryService {
    public CategoryDto create(CategoryDto categoryDto);
    public  CategoryDto update(String id,CategoryDto categoryDto);
    public  void delete(String id);
    public  CategoryDto get(String id);
    public PageableResponse<CategoryDto> getAll(int pageNumber,int pageSize,String sortBy,String sortDir);
}
