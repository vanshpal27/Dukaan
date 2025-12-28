package com.pro.Dukaan.Springbootmajor1.Controller;

import com.pro.Dukaan.Springbootmajor1.Dto.UserDto;
import com.pro.Dukaan.Springbootmajor1.Entity.User;
import com.pro.Dukaan.Springbootmajor1.Extra.Provider;
import com.pro.Dukaan.Springbootmajor1.Pagination.PageableResponse;
import com.pro.Dukaan.Springbootmajor1.Service.ServiceImplementation.FileServiceImple;
import com.pro.Dukaan.Springbootmajor1.Service.ServiceImplementation.UserServiceImple;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.util.StreamUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

@RestController
@RequestMapping("/user")
@SecurityRequirement(name = "bearerScheme")
@Tag(name = "UserController",description = "API's for user operation")
public class UserController {

    Logger logger = LoggerFactory.getLogger(UserController.class);
    @Autowired
    private  UserServiceImple userServiceImple;

    @Autowired
    private FileServiceImple fileServiceImple;

    @Value("${user.profile.image.path}")
    private  String path;

    @PostMapping()
    @Operation(summary = "Crate user",description = "API for creating user")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Success"),
            @ApiResponse(responseCode = "401", description = "Not authorized"),
            @ApiResponse(responseCode = "201", description = "New user created")
    })
    public ResponseEntity<UserDto> create( @RequestBody @Valid UserDto userDto)
    {
        userDto.setProvider(Provider.Self);
        return new ResponseEntity<>(userServiceImple.create(userDto), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get user",description = "API for getting user")
    public ResponseEntity<UserDto> get(@PathVariable String id)
    {
        return  new ResponseEntity<>(userServiceImple.getById(id),HttpStatus.ACCEPTED);
    }

    @GetMapping
    @Operation(summary = "Get all user",description = "API for getting all user")
    public PageableResponse<UserDto> getAll(@RequestParam(value = "pageNumber",defaultValue = "0",required = false) int number,@RequestParam(value =
    "pageSize",defaultValue = "5",required = false) int size,@RequestParam(value = "sortBy",defaultValue = "name",required = false) String by,@RequestParam(value = "sortDir",defaultValue = "asc",required = false) String dir)
    {
        return userServiceImple.getAll(number,size,by,dir);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update user",description = "API for updating user")
    public ResponseEntity<UserDto> update(@PathVariable String id,@RequestBody @Valid UserDto userDto)
    {
        return  new ResponseEntity<>(userServiceImple.update(id,userDto),HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete user",description = "API for deleting user")
    public ResponseEntity<String> delete(@PathVariable String id)
    {
        userServiceImple.delete(id);
        return  new ResponseEntity<>("Successfully Deleted",HttpStatus.ACCEPTED);
    }

    @PostMapping("/image/{id}")
    @Operation(summary = "Upload image ",description = "API for user image")
    public  ResponseEntity<String>  uploadImage(@PathVariable String id, @RequestParam(value = "image")MultipartFile file) throws IOException {

          String filename =  fileServiceImple.uploadImage(file,path);
          UserDto userDto = userServiceImple.getById(id);
          userDto.setImage(filename);

          userServiceImple.update(id,userDto);
          return  new ResponseEntity<>(filename, HttpStatus.CREATED);

    }

    @GetMapping("/image/{id}")
    @Operation(summary = "Getting user image",description = "API for getting user image")
    public  void getImage(@PathVariable String id,  HttpServletResponse httpServletResponse) throws IOException {
        UserDto userDto =  userServiceImple.getById(id);
        String userDtoImage = userDto.getImage();
        logger.info("userimagee : {}",userDto.getImage());
        InputStream inputStream = fileServiceImple.get(userDtoImage,path);
        httpServletResponse.setContentType(MediaType.IMAGE_JPEG_VALUE);
        StreamUtils.copy(inputStream,httpServletResponse.getOutputStream());

    }
}
