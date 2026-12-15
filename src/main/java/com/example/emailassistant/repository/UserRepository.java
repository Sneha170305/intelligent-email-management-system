package com.example.emailassistant.repository;

import com.example.emailassistant.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {
    public boolean existsByEmail(String email);
    public boolean existsByEmailAndIdNot(String email, Long id);
}
