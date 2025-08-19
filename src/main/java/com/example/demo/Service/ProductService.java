package com.example.demo.Service;

import com.example.demo.Exception.ProductNotFoundException;
import com.example.demo.entity.Product;
import com.example.demo.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    public ResponseEntity<?> saveAllProducts(@RequestBody List<Product> productList) {
        for(Product product : productList){
            productRepository.save(product);
        }
        return ResponseEntity.status(HttpStatus.ACCEPTED).body("Products Saved Successfully");
    }

    public List<Product> getProductsByName(String name){
        return productRepository.findByNameIgnoreCase(name);
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product getProductById(String id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product with ID " + id + " not found"));
    }

    public ResponseEntity<?> deleteProductById(String id) {
        Product productToBeDeleted = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product with ID " + id + " not found"));
        productRepository.delete(productToBeDeleted);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body("Product with id : " + id + " is deleted successfully");
    }

    public ResponseEntity<?> updatePrice(String id, double updatedPrice) {
        Product reqProduct = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product with ID " + id + " not found"));
        reqProduct.setPrice(updatedPrice);
        productRepository.save(reqProduct);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(reqProduct);
    }

    public List<Product> getPriceGreaterThanX(double price){
        return productRepository.findByPriceGreaterThan(price);
    }

    public List<Product> sortProductsByPrice(){
        return productRepository.findAll(Sort.by(Sort.Direction.ASC,"price"));
    }

    public ResponseEntity<?> deleteAllProduct(){
        productRepository.deleteAll();
        return ResponseEntity.status(200).body("All Product Data Deleted");
    }

    public List<Product> getProductsWithCategoryName(String categoryName){
        return productRepository.findByCategory_NameContainingIgnoreCase(categoryName);
    }

    public List<Product> getProductWithCategoryNameAndPrice(String categoryName, double price){
        return productRepository.findByCategory_NameContainingIgnoreCaseAndPriceLessThan(categoryName,price);
    }
}

