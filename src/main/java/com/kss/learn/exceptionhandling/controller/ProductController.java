package com.kss.learn.exceptionhandling.controller;

import com.kss.learn.exceptionhandling.entity.ErrorResponse;
import com.kss.learn.exceptionhandling.entity.Product;
import com.kss.learn.exceptionhandling.exception.ProductNotFoundException;
import com.kss.learn.exceptionhandling.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/product/v1")
public class ProductController {

    @Autowired
    ProductService productService;

    @GetMapping("/getProductById/{id}")
    public ResponseEntity<?> getProductById(@PathVariable("id") Integer id){
        Product product = productService.findById(id).orElseThrow(() -> new ProductNotFoundException("Product not found with Id " + id));
        return ResponseEntity.ok(product);

//        try {
//            Product product = productService.findById(id).orElseThrow(() -> new ProductNotFoundException("Product not found with Id " + id));
//            return ResponseEntity.ok(product);
//        } catch (ProductNotFoundException e) {
//            //throw e;
//            //ErrorResponse productNotFound = new ErrorResponse(LocalDateTime.now(), e.getMessage(), "Product not found");
//            //return new ResponseEntity<>(productNotFound, HttpStatus.NOT_FOUND);
//            return handleProductNotFoundException(e);
//        }
    }

    @GetMapping("/getProductByName/{name}")
    public ResponseEntity<?> getProductByName(@PathVariable String name){
        Product product = productService.findByName(name).orElseThrow(() -> new ProductNotFoundException("Product not found with Name " + name));
        return ResponseEntity.ok(product);

//        try {
//            Product product = productService.findByName(name).orElseThrow(() -> new ProductNotFoundException("Product not found with Name " + name));
//            return ResponseEntity.ok(product);
//        } catch (ProductNotFoundException e) {
//            //ErrorResponse productNotFound = new ErrorResponse(LocalDateTime.now(), e.getMessage(), "Product not found");
//            //return new ResponseEntity<>(productNotFound, HttpStatus.NOT_FOUND);
//            return handleProductNotFoundException(e);
//        }
    }

    @PostMapping("/addProduct")
    public ResponseEntity<Product> addProduct(@RequestBody Product product){
        Product createdProduct = productService.addProduct(product);
        return ResponseEntity.ok(createdProduct);
    }

//    @ExceptionHandler(ProductNotFoundException.class)
//    public ResponseEntity<?> handleProductNotFoundException(ProductNotFoundException e){
//        ErrorResponse productNotFound = new ErrorResponse(LocalDateTime.now(), e.getMessage(), "Product not found");
//        return new ResponseEntity<>(productNotFound, HttpStatus.NOT_FOUND);
//    }

}