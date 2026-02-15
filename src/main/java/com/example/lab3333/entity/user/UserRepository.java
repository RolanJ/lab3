package com.example.lab3333.entity.user;

import com.example.lab3333.entity.user.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}