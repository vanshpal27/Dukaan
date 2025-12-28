package com.pro.Dukaan.Springbootmajor1.Service.ServiceImplementation;

import com.pro.Dukaan.Springbootmajor1.Dto.UserDto;
import com.pro.Dukaan.Springbootmajor1.Entity.Role;
import com.pro.Dukaan.Springbootmajor1.Entity.User;
import com.pro.Dukaan.Springbootmajor1.Exception.ResourceNotFound;
import com.pro.Dukaan.Springbootmajor1.Pagination.PageableResponse;
import com.pro.Dukaan.Springbootmajor1.Repositery.RoleRepo;
import com.pro.Dukaan.Springbootmajor1.Repositery.UserRepo;
import com.pro.Dukaan.Springbootmajor1.Service.UserService;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class UserServiceImple implements UserService {

    Logger logger = LoggerFactory.getLogger(UserServiceImple.class);

    @Autowired
    private  UserRepo userRepo;

    @Autowired
    private  ModelMapper modelMapper ;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Value("${user.profile.image.path}")
    private  String imagePath;

    @Autowired
    private RoleRepo roleRepo;


    @Override
    public UserDto create(UserDto userDto) {
        String id  = UUID.randomUUID().toString();
        User user = modelMapper.map(userDto,User.class);
        user.setId(id);
        Role  role = roleRepo.findByRole("ROLE_NORMAL").orElse(null);
        if(role == null)
        {
            role = new Role();
            role.setId(UUID.randomUUID().toString());
            role.setRole("ROLE_NORMAL");
            List<Role> list = user.getRoleList();
            list.add(role);
            user.setRoleList(list);
        }
        else{
            List<Role> list = user.getRoleList();
            list.add(role);
            user.setRoleList(list);
        }

        user.setPassword(passwordEncoder.encode(userDto.getPassword()));
        return  modelMapper.map(userRepo.save(user),UserDto.class);
    }

    @Override
    public UserDto getById(String id) {
        return  modelMapper.map(userRepo.findById(id).orElseThrow(()-> new ResourceNotFound("ResourceNotFoundException")), UserDto.class);
    }

    @Override
    public PageableResponse<UserDto> getAll(int pageNumber, int pageSize, String sortBy, String sortDir) {
        Sort sort = (sortBy.equalsIgnoreCase("desc"))?(Sort.by(sortBy).descending()):(Sort.by(sortBy).ascending());
        Pageable pageable = PageRequest.of(pageNumber,pageSize,sort);
        Page<User> page = userRepo.findAll(pageable);
        List<User> list = page.getContent();
        List<UserDto> dtoList = list.stream().map(user -> (modelMapper.map(user, UserDto.class))).collect(Collectors.toList());

        PageableResponse<UserDto> pageableResponse = new PageableResponse<>();
        pageableResponse.setContent(dtoList);
        pageableResponse.setPageSize(page.getSize());
        pageableResponse.setPageNumber(page.getNumber());
        pageableResponse.setPageNumber(page.getTotalPages());
        pageableResponse.setTotalElement(page.getTotalElements());
        return  pageableResponse;

    }

    @Override
    public UserDto getByEmail(String email){

        return  modelMapper.map(userRepo.findByEmail(email).orElseThrow(()-> new ResourceNotFound("ResourceNotFoundException")), UserDto.class);

    }

    @Override
    public UserDto update(String id, UserDto userDto) {
        User  user = userRepo.findById(id).orElseThrow(()-> new ResourceNotFound("ResourceNotFoundException"));
         user.setId(userDto.getId());
         user.setEmail(userDto.getEmail());
         user.setGender(userDto.getGender());
         user.setPassword(userDto.getPassword());
         user.setImage(userDto.getImage());
         user.setName(userDto.getName());
         return  modelMapper.map(userRepo.save(user),UserDto.class);


    }

    @Override
    public void delete(String id) {
        User user = userRepo.findById(id).orElseThrow(() -> new ResourceNotFound("ResourceNotFoundException"));
        userRepo.deleteById(id);
        String fullPath = imagePath + user.getImage();

        try {
            Path path = Paths.get(fullPath);
            Files.delete(path);
        } catch (NoSuchFileException ex) {
            ex.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

         return  userRepo.findByEmail(username).orElseThrow(()-> new UsernameNotFoundException("USER NOT FOUND"));

    }
}
