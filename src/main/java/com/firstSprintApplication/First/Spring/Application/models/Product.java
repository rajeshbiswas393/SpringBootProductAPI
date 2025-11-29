package com.firstSprintApplication.First.Spring.Application.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

@Entity(name = "product")
public class Product extends BaseEntrity {
    private String title;
    private double price;
    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;
    @Column(length = 2000)
    private  String description;
    private String image;
}
