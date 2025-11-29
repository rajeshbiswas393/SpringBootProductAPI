package com.firstSprintApplication.First.Spring.Application.services;

import com.firstSprintApplication.First.Spring.Application.dtos.FakeStoreProductDTO;
import com.firstSprintApplication.First.Spring.Application.models.Category;
import com.firstSprintApplication.First.Spring.Application.models.Product;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.LinkedHashMap;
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

        //return convertToProduct(fakeStoreProductDTO);
       throw new RuntimeException();
    }

    @Override
    public List<Product> getAllProducts() {
        String url ="https://fakestoreapi.com/products";
        FakeStoreProductDTO[] fakeStoreProductDTOList = restTemplate.getForObject(url,FakeStoreProductDTO[].class);
        List<Product> productList = new ArrayList<>();
        System.out.print("Before loop");
        for(FakeStoreProductDTO fakeStoreProductDTO:fakeStoreProductDTOList)
        {
            productList.add(convertToProduct(fakeStoreProductDTO));
        }
        return productList;
    }

    @Override
    public Product createProduct(Product product) {
        String url = "https://fakestoreapi.com/products";
        FakeStoreProductDTO fakeStoreProductDTO = this.convertToDTO(product);
        fakeStoreProductDTO = this.restTemplate.postForObject(url,fakeStoreProductDTO,FakeStoreProductDTO.class);
        return convertToProduct(fakeStoreProductDTO);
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
        product.setImage(dto.getImage());

        return product;
    }

    public FakeStoreProductDTO convertToDTO(Product product) {
        if (product == null) {
            return null;
        }

        FakeStoreProductDTO dto = new FakeStoreProductDTO();
        dto.setId(product.getId());
        dto.setTitle(product.getTitle());
        dto.setPrice(product.getPrice());
        dto.setCategory(product.getCategory() != null ? product.getCategory().toString() : null);
        dto.setDescription(product.getDescription());
        dto.setImage(product.getImage());

        return dto;
    }

    public List<Product> findByCategoryId(long id){
        return new ArrayList<>();
    }
    public List<Category> getAllCatagories(){
        return new ArrayList<>();
    }

}
