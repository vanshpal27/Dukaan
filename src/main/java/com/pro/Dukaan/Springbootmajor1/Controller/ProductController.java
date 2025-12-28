package com.pro.Dukaan.Springbootmajor1.Controller;

import com.pro.Dukaan.Springbootmajor1.Dto.ProductDto;
import com.pro.Dukaan.Springbootmajor1.Dto.UserDto;
import com.pro.Dukaan.Springbootmajor1.Entity.Product;
import com.pro.Dukaan.Springbootmajor1.Pagination.PageableResponse;
import com.pro.Dukaan.Springbootmajor1.Service.FileService;
import com.pro.Dukaan.Springbootmajor1.Service.ProductService;
import com.pro.Dukaan.Springbootmajor1.Service.ServiceImplementation.FileServiceImple;
import com.pro.Dukaan.Springbootmajor1.Service.ServiceImplementation.ProductServiceImple;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.util.StreamUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

@RestController
@RequestMapping("/pro")
@SecurityRequirement(name = "bearerScheme")
@Tag(name = "ProductController",description = "API's for product operation")
public class ProductController {
    @Autowired
    private ProductServiceImple productServiceImple;

    @Autowired
    private FileServiceImple fileServiceImple;

    @Value("${product.image.path}")
    private String path;

    @PostMapping
    @Operation(summary = "Crate product",description = "API for creating product")
    public ResponseEntity<ProductDto> create(@RequestBody @Valid  ProductDto productDto )
    {
        return  new ResponseEntity<>(productServiceImple.create(productDto), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Get product",description = "API for getting product")
    public ResponseEntity<ProductDto> get(@PathVariable String id)
    {
        return  new ResponseEntity<>(productServiceImple.get(id),HttpStatus.ACCEPTED);
    }

    @GetMapping
    @Operation(summary = "Get all product",description = "API for getting all product")
    public ResponseEntity<PageableResponse<ProductDto>> getAll(@RequestParam(value = "pageNumber",defaultValue = "0",required = false)int number,@RequestParam(value = "pageSize",defaultValue = "5",required = false) int size,@RequestParam(value = "sortBy",defaultValue = "title",required = false) String by,@RequestParam(value = "sortDir",defaultValue = "asc",required = false) String dir){
        return  new ResponseEntity<>(productServiceImple.getAll(number,size,by,dir),HttpStatus.ACCEPTED);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update product",description = "API for updating product")
    public  ResponseEntity<ProductDto> update(@PathVariable String id,@RequestBody @Valid  ProductDto productDto)
    {
        return  new ResponseEntity<>(productServiceImple.update(id,productDto),HttpStatus.ACCEPTED);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete product",description = "API for deleting product")
    public  ResponseEntity<String> delete(@PathVariable String id)
    {
        productServiceImple.delete(id);
        return  new ResponseEntity<>("Successfully Deleted",HttpStatus.ACCEPTED);
    }

    @PostMapping("/image/{id}")
    @Operation(summary = "Upload image",description = "API for uploading product image")
    public  ResponseEntity<String> uploadImage(@PathVariable String id, @RequestParam(value = "image") MultipartFile multipartFile) throws IOException {
        String filename =  fileServiceImple.uploadImage(multipartFile,path);
        ProductDto userDto = productServiceImple.get(id);
        userDto.setImage(filename);
        productServiceImple.update(id,userDto);
        return  new ResponseEntity<>(filename, HttpStatus.ACCEPTED);

    }

    @GetMapping("/image/{id}")
    @Operation(summary = "Crate product",description = "API for creating product")
    public  void  getImage(@PathVariable String id,  HttpServletResponse httpServletResponse) throws IOException {
        ProductDto productDto =  productServiceImple.get(id);
        String productDtoImage = productDto.getImage();
        InputStream inputStream = fileServiceImple.get(productDtoImage,path);
        httpServletResponse.setContentType(MediaType.IMAGE_JPEG_VALUE);
        StreamUtils.copy(inputStream,httpServletResponse.getOutputStream());
    }

    @PostMapping("/cat/{id}")
    @Operation(summary = "Crate product with category",description = "API for creating product with category")
    public  ResponseEntity<ProductDto> createWithCategory(@RequestBody @Valid ProductDto productDto,@PathVariable(value = "id") String categoryId)
    {
        return  new ResponseEntity<>(productServiceImple.createWithCategory(productDto,categoryId),HttpStatus.ACCEPTED);
    }

    @PutMapping("/cat/{proId}/{catId}")
    @Operation(summary = "Update product Category ",description = "API for updating product category")
    public ResponseEntity<ProductDto> updateCategory(@PathVariable String proId,@PathVariable String catId)
    {
        return  new ResponseEntity<>(productServiceImple.updateWithCategory(proId,catId),HttpStatus.ACCEPTED);
    }

    @GetMapping("/prolist/{categoryId}")
    @Operation(summary = "Get all product",description = "API for getting all product")
    public  ResponseEntity<PageableResponse<ProductDto>> getAllProduct(@PathVariable String categoryId,@RequestParam(value = "pageNumber",defaultValue = "0",required = false) int no,@RequestParam(value = "pageSize",defaultValue = "5",required = false) int size)
    {
        return  new ResponseEntity<>(productServiceImple.getAllProOfCat(categoryId,no,size),HttpStatus.ACCEPTED);
    }
}

