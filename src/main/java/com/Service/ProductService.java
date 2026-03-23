package com.Service;


import com.Entityq1.Product;

import java.util.List;
import java.util.Optional;


public interface ProductService {

    List<Product> getAllProducts();

    Optional<Product> getProductById(Long id);

    Product saveProduct(Product product);

    List<Product> getByCategory(String category);

    List<Product> getCheaperThan(Double price);
}