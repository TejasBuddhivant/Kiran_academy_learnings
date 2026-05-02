package com.Repository;

import com.Entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Service;

import java.util.List;
//@EnableJpaRepositories
@Service
public interface ProductRepository extends JpaRepository<Product, Integer> {
//    List<Product> findByPCategory(String p_category);
//    Integer getTotalInventoryCount();
@Query("SELECT SUM(p.p_quantity) FROM Product p")
Long getTotalInventoryQuantity();
}

