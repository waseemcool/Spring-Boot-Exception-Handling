package com.kss.learn.exceptionhandling.controller;

import com.kss.learn.exceptionhandling.entity.ErrorResponse;
import com.kss.learn.exceptionhandling.exception.ProductNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

//@ControllerAdvice
@RestControllerAdvice
public class GlobalExceptionHandler {

//    @ExceptionHandler(ProductNotFoundException.class)
//    @ResponseBody
//    public String handleProductNotFoundException(ProductNotFoundException e){
//        return "Error";
//    }

    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<?> handleProductNotFoundException(ProductNotFoundException e){
        ErrorResponse productNotFound = new ErrorResponse(LocalDateTime.now(), e.getMessage(), "Product not found");
        return new ResponseEntity<>(productNotFound, HttpStatus.NOT_FOUND);
    }

}