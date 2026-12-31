package com.firstSprintApplication.First.Spring.Application.controllers;

import com.firstSprintApplication.First.Spring.Application.dtos.OrderRequest;
import com.firstSprintApplication.First.Spring.Application.dtos.UserRegistrationRequest;
import com.firstSprintApplication.First.Spring.Application.models.User;
import com.firstSprintApplication.First.Spring.Application.services.RegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class RegistrationController {

    @Autowired
    RegistrationService registrationService;

    @PostMapping("/registration")
    public Map<String,Object> sendEmail(@RequestBody UserRegistrationRequest userRegistrationRequest) {
        User newUser = registrationService.userRegistrationService(userRegistrationRequest);
        Map<String,Object> res = new HashMap<>();
        res.put("status","SUCCESS");
        res.put("user",newUser);
        return res;
    }
}
