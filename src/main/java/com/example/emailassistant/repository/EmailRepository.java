package com.example.emailassistant.repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.emailassistant.entity.Email;


public interface EmailRepository extends JpaRepository<Email,Long> {
    List<Email> findByUserId(Long userId);
}
