package com.firstSprintApplication.First.Spring.Application.models;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity(name = "category")
public class Category extends BaseEntrity {
    private String title;
}
