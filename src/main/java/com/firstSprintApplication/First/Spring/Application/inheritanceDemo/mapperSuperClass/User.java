package com.firstSprintApplication.First.Spring.Application.inheritanceDemo.mapperSuperClass;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Inheritance(strategy = InheritanceType.JOINED)
@Entity(name = "it_user")
public class User {
    @Id
    private long id;
    private String name;
    private String email;
    private String password;
}
