package com.firstSprintApplication.First.Spring.Application.dtos;

import lombok.Data;

@Data
public class UserRegistrationRequest {
    private String firstName;
    private String lastname;
    private String email;
    private String phone;
}
