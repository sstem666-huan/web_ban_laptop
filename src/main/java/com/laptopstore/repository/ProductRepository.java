package com.laptopstore.repository;

import com.laptopstore.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByCategoryId(Long categoryId);//loc san pham theo id danh muc
    List<Product> findByNameContainingIgnoreCase(String keyword);//tim kiem san pham theo tu khoa
}