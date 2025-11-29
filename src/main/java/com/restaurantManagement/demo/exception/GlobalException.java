package com.restaurantManagement.demo.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalException {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<String> resourseNotfound(ResourceNotFoundException ex)
    {
          return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
    }

}
