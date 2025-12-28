package com.pro.Dukaan.Springbootmajor1.Service.ServiceImplementation;

import com.pro.Dukaan.Springbootmajor1.Dto.CategoryDto;
import com.pro.Dukaan.Springbootmajor1.Entity.Category;
import com.pro.Dukaan.Springbootmajor1.Exception.ResourceNotFound;
import com.pro.Dukaan.Springbootmajor1.Pagination.PageableResponse;
import com.pro.Dukaan.Springbootmajor1.Repositery.CategoryRepo;
import com.pro.Dukaan.Springbootmajor1.Service.CategoryService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class CategoryServiceImple implements CategoryService {

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private CategoryRepo categoryRepo;

    @Override
    public CategoryDto create(CategoryDto categoryDto) {
        String UUID = java.util.UUID.randomUUID().toString();
        categoryDto.setId(UUID);

       return modelMapper.map(categoryRepo.save(modelMapper.map(categoryDto, Category.class)), CategoryDto.class);
    }

    @Override
    public CategoryDto update(String id, CategoryDto categoryDto) {
        Category category = categoryRepo.findById(id).orElseThrow(()-> new ResourceNotFound());
        category.setTitle(categoryDto.getTitle());
        category.setDescription(categoryDto.getDescription());
        return modelMapper.map(categoryRepo.save(category), CategoryDto.class);

    }

    @Override
    public void delete(String id) {
        categoryRepo.findById(id).orElseThrow(()-> new ResourceNotFound());
        categoryRepo.deleteById(id);

    }

    @Override
    public CategoryDto get(String id) {
           return  modelMapper.map(categoryRepo.findById(id).orElseThrow(()-> new ResourceNotFound()), CategoryDto.class);
    }

    @Override
    public PageableResponse<CategoryDto> getAll(int pageNumber,int pageSize,String sortBy,String sortDir) {
        Sort sort = (sortDir.equalsIgnoreCase("desc"))?(Sort.by(sortBy).ascending()):(Sort.by(sortBy).descending());
        Pageable pageable = PageRequest.of(pageNumber,pageSize,sort);
        Page<Category> page = categoryRepo.findAll(pageable);
        List<Category> list = page.getContent();
        List<CategoryDto> list1 = list.stream().map(category->modelMapper.map(category, CategoryDto.class)).collect(Collectors.toList());
        PageableResponse<CategoryDto> pageableResponse = new PageableResponse<>();
        pageableResponse.setContent(list1);
        pageableResponse.setPageSize(page.getSize());
        pageableResponse.setPageNumber(page.getNumber());
        pageableResponse.setTotalElement(page.getTotalElements());
        pageableResponse.setTotalPages(page.getTotalPages());
        return pageableResponse;
    }
}
