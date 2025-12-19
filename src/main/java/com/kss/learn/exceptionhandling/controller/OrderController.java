package com.kss.learn.exceptionhandling.controller;

import com.kss.learn.exceptionhandling.entity.ErrorResponse;
import com.kss.learn.exceptionhandling.exception.ProductNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
public class OrderController {

    @GetMapping("/getOrderById/{id}")
    public ResponseEntity<?> getOrderById(@PathVariable int id){
        throw new ProductNotFoundException("Product for Order is not found");
    }

//    @ExceptionHandler(ProductNotFoundException.class)
//    public ResponseEntity<?> handleProductNotFoundException(ProductNotFoundException e){
//        ErrorResponse productNotFound = new ErrorResponse(LocalDateTime.now(), e.getMessage(), "Product not found");
//        return new ResponseEntity<>(productNotFound, HttpStatus.NOT_FOUND);
//    }

}