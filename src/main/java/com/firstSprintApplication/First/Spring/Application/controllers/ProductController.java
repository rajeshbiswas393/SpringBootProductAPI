package com.firstSprintApplication.First.Spring.Application.controllers;

import com.firstSprintApplication.First.Spring.Application.models.Product;
import com.firstSprintApplication.First.Spring.Application.services.FakeStoreProductService;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController {

    FakeStoreProductService productService;

    ProductController(FakeStoreProductService productService)
    {
        this.productService = productService;
    }

    @GetMapping("/product/{id}")
    public Product getProductById(@PathVariable("id") long id){
        return productService.getProductById(id);
    }


    @GetMapping("/products")
    public List<Product> getAllProducts(){
        List<Product> products = new ArrayList<Product>();
        return products;
    }

    @PostMapping("/create")
    public Product createProduct(@RequestBody Product product)
    {
        return new Product();
    }

    @PatchMapping("/update/{id}")
    public Product updateProduct(@PathVariable("id") long id,@RequestBody Product product)
    {
        return new Product();
    }
    @DeleteMapping("product/{id}")
    public Product deleteProductById(@PathVariable("id") long id)
    {
        return new Product();
    }
}
