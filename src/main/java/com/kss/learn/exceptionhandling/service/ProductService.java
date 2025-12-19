package com.kss.learn.exceptionhandling.service;

import com.kss.learn.exceptionhandling.entity.Product;
import com.kss.learn.exceptionhandling.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepo productRepo;

    public Optional<Product> findById(Integer id) {
        return productRepo.findById(id);
    }

    public Optional<Product> findByName(String name) {
        return productRepo.findByName(name);
    }

    public Product addProduct(Product product) {
        return productRepo.save(product);
    }
}