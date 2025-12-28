package com.pro.Dukaan.Springbootmajor1.Repositery;

import com.pro.Dukaan.Springbootmajor1.Entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepo extends JpaRepository<Role,String> {
    Optional<Role> findByRole(String role);
}
