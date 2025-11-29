package com.firstSprintApplication.First.Spring.Application.services;

import com.firstSprintApplication.First.Spring.Application.models.Category;
import com.firstSprintApplication.First.Spring.Application.models.Product;
import com.firstSprintApplication.First.Spring.Application.repos.CategoryRepo;
import com.firstSprintApplication.First.Spring.Application.repos.ProductRepo;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Primary
public class SelfProductService implements ProductService {

    @Autowired
    private ProductRepo productRepo;

    @Autowired
    private CategoryRepo categoryRepo;

    @Override
    public  Product getProductById(long id) {
        Optional<Product> product = productRepo.findById(id);
        if(product.isEmpty()){
            throw new EntityNotFoundException();
        }
        return product.get();
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepo.findAll();
    }

    @Override
    public Product createProduct(Product product) {
            Category category = product.getCategory();
            String currentDateTime = LocalDateTime.now().toString();
            System.out.println("Creating product {} : " + product);
            System.out.println("Category ID :"+category.getId());
            product.setCreatedAt(currentDateTime);
            product.setUpdatedAt(currentDateTime);
            if (category.getId() == 0) {
                System.out.println("Category Name: "+category.getTitle());
                category.setCreatedAt(currentDateTime);
                category.setUpdatedAt(currentDateTime);
                Category savedCategoey = categoryRepo.save(category);
                product.setCategory(savedCategoey);
            }
            Product savedProduct = productRepo.save(product);
            return savedProduct;
    }

    @Override
    public Product updateProduct(Product product, long id) {
        //Product product1 = (Product) productRepo.findById(id);
        return null;
    }

    @Override
    public Product deleteProduct(long id) {
        productRepo.deleteById(id);
        return null;
    }

    public List<Product> findByCategoryId(long id){
        return productRepo.findByCategoryId(id);
    }
    public List<Category> getAllCatagories(){
        System.out.println("Get list of all categories service ............");
        return categoryRepo.findAll();
    }
}
