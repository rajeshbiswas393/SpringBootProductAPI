package com.firstSprintApplication.First.Spring.Application.controllers;

import com.firstSprintApplication.First.Spring.Application.exceptions.ProductLimitReachedException;
import com.firstSprintApplication.First.Spring.Application.models.Category;
import com.firstSprintApplication.First.Spring.Application.models.Product;
import com.firstSprintApplication.First.Spring.Application.services.FakeStoreProductService;
import com.firstSprintApplication.First.Spring.Application.services.ProductService;
import com.firstSprintApplication.First.Spring.Application.services.SelfProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController {

    @Autowired
    SelfProductService productService;

    ProductController(SelfProductService productService)
    {
        this.productService = productService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable("id") long id) throws ProductLimitReachedException {

          /*  if(id>20)
            {
                System.out.print("Product limit reached");
                throw new ProductLimitReachedException("Product limit reached");
            } */

            return new ResponseEntity<>(productService.getProductById(id), HttpStatus.OK);
    }


    @GetMapping("/products")
    public List<Product> getAllProducts(){
        System.out.print("in the controller");
        return productService.getAllProducts();
    }

    @GetMapping("/categories")
    public List<Category> getAllCategories(){
        System.out.print("in the controller");
        return productService.getAllCatagories();
    }

    @GetMapping("/getProductsByCatagory/{id}")
    public List<Product> getProductsByCatagory(@PathVariable("id") long id){
        System.out.print("in the controller");
        return productService.findByCategoryId(id);
    }


    @PostMapping("/create")
    public Product createProduct(@RequestBody Product product)
    {
        return productService.createProduct(product);
    }

    @PatchMapping("/update/{id}")
    public Product updateProduct(@PathVariable("id") long id,@RequestBody Product product)
    {
        return new Product();
    }
    @DeleteMapping("/{id}")
    public Product deleteProductById(@PathVariable("id") long id)
    {
        return new Product();
    }
}
