package com.firstSprintApplication.First.Spring.Application.services;

import com.firstSprintApplication.First.Spring.Application.dtos.UserRegistrationRequest;
import com.firstSprintApplication.First.Spring.Application.models.User;
import com.firstSprintApplication.First.Spring.Application.repos.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RegistrationService {

    @Autowired
    UserRepository userRepository;

   public User userRegistrationService(UserRegistrationRequest userRegistrationRequest){
        User newUser = new User();
        newUser.setEmail(userRegistrationRequest.getEmail());
        newUser.setFirstName(userRegistrationRequest.getFirstName());
        newUser.setLastname(userRegistrationRequest.getLastname());
        newUser.setPhone(userRegistrationRequest.getPhone());

        return userRepository.save(newUser);
    }
}
