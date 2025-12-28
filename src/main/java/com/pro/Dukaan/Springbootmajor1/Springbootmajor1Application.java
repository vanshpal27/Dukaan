package com.pro.Dukaan.Springbootmajor1;

import com.pro.Dukaan.Springbootmajor1.Entity.Role;
import com.pro.Dukaan.Springbootmajor1.Entity.User;
import com.pro.Dukaan.Springbootmajor1.Repositery.RoleRepo;
import com.pro.Dukaan.Springbootmajor1.Repositery.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.ProxyAsyncConfiguration;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

import java.util.List;
import java.util.UUID;


@SpringBootApplication
@EnableWebMvc
public class Springbootmajor1Application implements CommandLineRunner {

	@Autowired
	private PasswordEncoder passwordEncoder;
	@Autowired
	private RoleRepo roleRepo;

	@Autowired
	UserRepo userRepo;
	public static void main(String[] args) {
		SpringApplication.run(Springbootmajor1Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

		Role role1 = roleRepo.findByRole("ROLE_NORMAL").orElse(null);
		if(role1 == null)
		{
			role1 = new Role();
			role1.setId(UUID.randomUUID().toString());
			role1.setRole("ROLE_NORMAL");
			roleRepo.save(role1);
		}



		Role role2 = roleRepo.findByRole("ROLE_ADMIN").orElse(null);
		if(role2 == null)
		{
			role2 = new Role();
			role2.setId(UUID.randomUUID().toString());
			role2.setRole("ROLE_ADMIN");
			roleRepo.save(role2);
		}

		User user = userRepo.findByName("me").orElse(null);
		if(user== null)
		{
			user = User.builder().id(UUID.randomUUID().toString()).email("mnb").password(passwordEncoder.encode("mnb")).name("me").roleList(List.of(role2)).build();
			userRepo.save(user);
		}

	}
}
