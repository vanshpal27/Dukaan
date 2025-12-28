package com.pro.Dukaan.Springbootmajor1.Repositery;

import com.pro.Dukaan.Springbootmajor1.Entity.CartProduct;
import org.hibernate.type.descriptor.converter.spi.JpaAttributeConverter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CartProductRepo extends JpaRepository<CartProduct,Integer> {
}
