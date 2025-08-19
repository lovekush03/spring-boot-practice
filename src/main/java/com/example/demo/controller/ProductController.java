package com.example.demo.controller;

import com.example.demo.Service.ProductService;
import com.example.demo.entity.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    //Insert one product
    @PostMapping
    public Product saveProduct(@RequestBody Product product) {
        return productService.saveProduct(product);
    }

    //Insert Multiple products
    @PostMapping("/insertMany")
    public ResponseEntity<?> saveAllProducts(@RequestBody List<Product> productList) {
        return productService.saveAllProducts(productList);
    }

    //Display all products
    @GetMapping
    public List<Product> displayAllProducts() {
        return productService.getAllProducts();
    }

    //Get Products By Name
    @GetMapping("/name/{name}")
    public List<Product> getProductByName(@PathVariable String name) {
        return productService.getProductsByName(name);
    }

    //Get Products Greater than X Price
    @GetMapping("/price/{price}")
    public List<Product> getProductsGreaterThanX(@PathVariable double price) {
        return productService.getPriceGreaterThanX(price);
    }

    //Get Product by ID
    @GetMapping("/{id}")
    public Product getProductById(@PathVariable String id) {
        return productService.getProductById(id);
    }

    //Sort Products by price
    @GetMapping("/sortByPrice")
    public List<Product> getProductsSortedByPrice() {
        return productService.sortProductsByPrice();
    }

    //Delete a product by its ID
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable String id) {
        return productService.deleteProductById(id);
    }

    //Delete all product entries
    @DeleteMapping("/delete")
    public ResponseEntity<?> deleteAll() {
        return productService.deleteAllProduct();
    }

    //Update Price of Product by its ID
    @PutMapping("/updatePrice/{id}/{updatedPrice}")
    public ResponseEntity<?> updatePriceById(
            @PathVariable String id,
            @PathVariable double updatedPrice) {
        return productService.updatePrice(id, updatedPrice);
    }

    //Fetch all Products with given Category name
    @GetMapping("/category/{categoryName}")
    public List<Product> getProductsByCategoryName(@PathVariable String categoryName) {
        return productService.getProductsWithCategoryName(categoryName);
    }

    //Fetch all Products with Category Name X and having Price less than Y
    @GetMapping("/category/{category}/price/{price}")
    public List<Product> getProductsWithCategoryNameAndPrice(
            @PathVariable String category,
            @PathVariable double price
    ) {
        return productService.getProductWithCategoryNameAndPrice(category,price);
    }
}
