package com.example.eCommerceApp.repository;

import com.example.eCommerceApp.models.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface Repository extends JpaRepository<Product,Long> {
    List<Product> findByName(String name);

    List<Product> findByPriceLessThan(Double price);

    List<Product> findByStockQuantityGreaterThan(Integer quantity);
}
