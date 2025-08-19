package com.example.demo.repository;

import com.example.demo.entity.Product;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends MongoRepository<Product, String> {
    // You can define custom query methods if needed
    List<Product> findByName(String name);
    List<Product> findByNameIgnoreCase(String name);
    List<Product> findByNameContainingIgnoreCase(String name);
    List<Product> findByPriceGreaterThan(double price);
    List<Product> findByPriceGreaterThanEqual(double price);
    List<Product> findByCategory_NameContainingIgnoreCase(String categoryName);
    List<Product> findByCategory_NameContainingIgnoreCaseAndPriceLessThan(String categoryName, double price);
}

