package com.firstSprintApplication.First.Spring.Application.inheritanceDemo.mapperSuperClass;

import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

@Entity(name = "mps_mentor")
public class Mentor extends User {
    String companyName;
    double averageRating;
}
