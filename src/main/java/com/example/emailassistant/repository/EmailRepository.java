package com.example.emailassistant.repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.emailassistant.entity.Email;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;


public interface EmailRepository extends JpaRepository<Email,Long> {
    List<Email> findByUserId(Long userId);
    Page <Email> findByUserIdAndCategory(Long userId, String category, Pageable pageable);
    Page<Email> findByUserIdAndIsImportantTrue(Long userId, Pageable pageable);
    Page<Email> findByUserIdAndIsReadFalse(Long userId, Pageable pageable);
    Page<Email> findByUserIdAndSubjectContainingIgnoreCaseOrUserIdAndBodyContainingIgnoreCase(Long userId1, String subject, Long userId2, String body, Pageable pageable); 
    void deleteByUserId(Long userId);
    Page<Email> findByUserIdAndSenderContainingIgnoreCase(Long userId, String sender, Pageable pageable);
    Page<Email> findByUserId(Long userId, Pageable pageable);//Pageable ->Describes the requested pagination and sorting
}
