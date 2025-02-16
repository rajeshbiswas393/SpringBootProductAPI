package com.firstSprintApplication.First.Spring.Application.services;

import com.firstSprintApplication.First.Spring.Application.dtos.FakeStoreProductDTO;
import com.firstSprintApplication.First.Spring.Application.models.Category;
import com.firstSprintApplication.First.Spring.Application.models.Product;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class FakeStoreProductService implements ProductService {

    private RestTemplate restTemplate;

    FakeStoreProductService(RestTemplate restTemplate)
    {
        this.restTemplate = restTemplate;
    }

    @Override
    public Product getProductById(long id) {
        String url = "https://fakestoreapi.com/products/"+id;
        FakeStoreProductDTO fakeStoreProductDTO = this.restTemplate.getForObject(url, FakeStoreProductDTO.class);

        return convertToProduct(fakeStoreProductDTO);
    }

    @Override
    public List<Product> getAllProducts() {
        return List.of();
    }

    @Override
    public Product createProduct(Product product) {
        return null;
    }

    @Override
    public Product updateProduct(Product product, long id) {
        return null;
    }

    @Override
    public Product deleteProduct(long id) {
        return null;
    }

    public static Product convertToProduct(FakeStoreProductDTO dto) {
        if (dto == null) {
            return null;
        }

        Product product = new Product();
        product.setId(dto.getId());
        product.setTitle(dto.getTitle());
        product.setPrice(dto.getPrice());
        product.setDescription(dto.getDescription());

        // Convert category (Assuming Category ID is unknown, we create a new object with title)
        Category category = new Category();
        category.setId(0); // If there's a way to determine category ID, set it here
        category.setTitle(dto.getCategory());

        product.setCategory(category);

        return product;
    }

}
