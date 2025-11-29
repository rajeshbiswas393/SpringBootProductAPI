package com.firstSprintApplication.First.Spring.Application.repos;

import com.firstSprintApplication.First.Spring.Application.models.Product;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepo extends JpaRepository<Product, Long> {
    Optional<Product> findById(Long id);
    @Override
    Product save(Product product);
    void delete(Product product);
    @EntityGraph(attributePaths = {"category"})
    List<Product> findByCategoryId(Long categoryId);

  /* @Query("Select title,description form product where id=:id");
    someRandomQuery(@Param("id") Long id)*/
}
