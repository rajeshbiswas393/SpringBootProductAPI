package com.firstSprintApplication.First.Spring.Application.advices;


import com.firstSprintApplication.First.Spring.Application.exceptions.ProductLimitReachedException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;



public class ExceptionHandler {

    @org.springframework.web.bind.annotation.ExceptionHandler(RuntimeException.class)
    public ResponseEntity<String> handleExcption()
    {
        System.out.println("Something went wrong");
        return new ResponseEntity<>("Something went wrong", HttpStatus.NOT_FOUND);
    }

    @org.springframework.web.bind.annotation.ExceptionHandler(ProductLimitReachedException.class)
    public ResponseEntity<String> productLimitReachedExcption()
    {
        System.out.println("Product limit have been reached");
        return new ResponseEntity<>("Product limit have been reached", HttpStatus.NOT_FOUND);
    }
}
