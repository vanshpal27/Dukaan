package com.pro.Dukaan.Springbootmajor1.Repositery;


import com.pro.Dukaan.Springbootmajor1.Entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepo  extends JpaRepository<Category,String> {
}
