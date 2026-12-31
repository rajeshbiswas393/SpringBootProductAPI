package com.firstSprintApplication.First.Spring.Application.repos;

import com.firstSprintApplication.First.Spring.Application.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {
}