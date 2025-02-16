package com.firstSprintApplication.First.Spring.Application.services;

import com.firstSprintApplication.First.Spring.Application.models.Product;

import java.util.List;

public interface ProductService {
    public Product getProductById(long id);
    public List<Product> getAllProducts();
    public Product createProduct(Product product);
    public Product updateProduct(Product product, long id);
    public Product deleteProduct(long id);
}
