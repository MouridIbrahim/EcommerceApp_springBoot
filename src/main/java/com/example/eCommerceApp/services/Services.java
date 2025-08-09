package com.example.eCommerceApp.services;

import com.example.eCommerceApp.models.Product;
import com.example.eCommerceApp.repository.Repository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Services {

    private Repository repository;

    public Services(Repository repository) {
        this.repository = repository;
    }

    @Transactional
    public Product createProduct(String name, Double price, Integer stockQuantity){
        Product product = new Product(name,price,stockQuantity);
        return repository.save(product);
    }

    public List<Product> getAllProducts(){
        return repository.findAll();
    }

    public List<Product> getProductsByName(String name){
        return repository.findByName(name);
    }

    public List<Product> getProductCheaperThan(Double price){
        return repository.findByPriceLessThan(price);
    }

    public List<Product> getProductsInStock(Integer minQuantity) {
        return repository.findByStockQuantityGreaterThan(minQuantity);
    }
}
