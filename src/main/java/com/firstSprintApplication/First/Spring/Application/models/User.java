package com.firstSprintApplication.First.Spring.Application.models;

import jakarta.annotation.*;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "users")
public class User extends BaseEntrity {
    private String firstName;
    private String lastname;
    @Column(unique = true, nullable = false)
    private String email;
    private String phone;
}
