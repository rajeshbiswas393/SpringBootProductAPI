package com.firstSprintApplication.First.Spring.Application.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class RestAPIController {
    @GetMapping("/login")
    public String login()
    {
        return "User Login";
    }
    @GetMapping("/registration")
    public String registration()
    {
        return "Registration";
    }

    @GetMapping("/products")
    public String products()
    {
        return "Products";
    }
}
