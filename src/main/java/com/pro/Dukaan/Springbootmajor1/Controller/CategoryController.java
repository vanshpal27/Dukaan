package com.pro.Dukaan.Springbootmajor1.Controller;

import com.pro.Dukaan.Springbootmajor1.Dto.CategoryDto;
import com.pro.Dukaan.Springbootmajor1.Pagination.PageableResponse;
import com.pro.Dukaan.Springbootmajor1.Repositery.CategoryRepo;
import com.pro.Dukaan.Springbootmajor1.Service.CategoryService;
import com.pro.Dukaan.Springbootmajor1.Service.ServiceImplementation.CategoryServiceImple;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cat")
@SecurityRequirement(name = "bearerScheme")
@Tag(name = "CategoryController",description = "API's for category operation")
public class CategoryController {

    @Autowired
    private CategoryServiceImple categoryService;

    @PostMapping
    @Operation(summary = "Crate Category",description = "API for creating category")
    public ResponseEntity<CategoryDto> create(@RequestBody @Valid CategoryDto categoryDto)
    {
        return  new ResponseEntity<>(categoryService.create(categoryDto), HttpStatus.CREATED);
    }

    @GetMapping("/get/{id}")
    @Operation(summary = "Get Category",description = "API for getting category")
    public  ResponseEntity<CategoryDto> get(@PathVariable String id)
    {
        return  new ResponseEntity<>( categoryService.get(id),HttpStatus.ACCEPTED);
    }

    @GetMapping
    @Operation(summary = "Get all Category",description = "API for get all category")
    public  ResponseEntity<PageableResponse<CategoryDto>> getAll(@RequestParam(value =  "pageNumber",defaultValue = "0",required = false) int number,@RequestParam(value = "pageSize",defaultValue = "5",required = false) int size, @RequestParam(value = "SortBy",defaultValue = "id",required = false) String by,@RequestParam(value = "SortDir",defaultValue = "asc",required = false)
                                                                 String dir){
        return  new ResponseEntity<>(categoryService.getAll(number,size,by,dir),HttpStatus.ACCEPTED);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update Category",description = "API for update category")
    public ResponseEntity<CategoryDto> update(@PathVariable String id, @RequestBody @Valid CategoryDto categoryDto) {
        return new ResponseEntity<>(categoryService.update(id,categoryDto),HttpStatus.ACCEPTED);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "delete Category",description = "API for deleting category")
    public  ResponseEntity<String> delete(@PathVariable String id )
    {
        categoryService.delete(id);
        return  new ResponseEntity<>("Successfully delete",HttpStatus.ACCEPTED);
    }
}

//    @DeleteMapping("/cart/cartPro/{userId}/{cartProductId}")
//    public  ResponseEntity<CartDto> deleteCartProductFromCart(@PathVariable String userId,@PathVariable int cartProductId)
//    {
//
//        return  new ResponseEntity<>(cartServiceImple.removingCartProductFromCart(userId,cartProductId),HttpStatus.ACCEPTED);
//
//    }
//
//    @DeleteMapping("/cartPro/{id}")
//    public  ResponseEntity<String> deleteCartProduct(@PathVariable int id)
//    {
//        cartServiceImple.removeCartProduct(id);
//        return  new ResponseEntity("Successfully Deleted",HttpStatus.ACCEPTED);
//    }
//
//    @DeleteMapping("/allCartPro/{id}")
//    public  ResponseEntity<String> deleteAllCartProduct(@PathVariable String id)
//    {
//         cartServiceImple.removeAllCartProducts(id);
//         return  new ResponseEntity<>("Successfully Removed",HttpStatus.ACCEPTED);
//    }
//
//    @GetMapping("/{id}")
//    public  ResponseEntity<CartDto> get(String id)
//    {
//        return  new ResponseEntity<>(cartServiceImple.getCart(id),HttpStatus.ACCEPTED);
//    }

