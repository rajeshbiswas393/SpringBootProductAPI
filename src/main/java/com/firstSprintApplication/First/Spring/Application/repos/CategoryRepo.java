package com.firstSprintApplication.First.Spring.Application.repos;

import com.firstSprintApplication.First.Spring.Application.models.Category;
import com.firstSprintApplication.First.Spring.Application.models.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CategoryRepo extends JpaRepository<Category,Long> {
    Category save(Category category);
    Optional<Category> findById(Long id);
}
