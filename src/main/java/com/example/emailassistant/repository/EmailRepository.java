package com.example.emailassistant.repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.emailassistant.entity.Email;


public interface EmailRepository extends JpaRepository<Email,Long> {
    List<Email> findByUserId(Long userId);
    List <Email> findByUserIdAndCategory(Long userId, String category);
    List<Email> findByUserIdAndIsImportantTrue(Long userId, boolean isImportant);
    List<Email> findByUserIdAndIsReadFalse(Long userId, boolean isRead);
    List<Email> findByUserIdAndSubjectContainingIgnoreCaseOrUserIdAndBodyContainingIgnoreCase(Long userId1, String subject, Long userId2, String body); 
    void deleteByUserId(Long userId);
    List<Email> findByUserIdAndSenderContainingIgnoreCase(Long userId, String sender);
}
