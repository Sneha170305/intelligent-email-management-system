package com.example.emailassistant.service;
import org.springframework.stereotype.Service;
import java.util.List;
import com.example.emailassistant.entity.Email;
import com.example.emailassistant.entity.User;
import com.example.emailassistant.repository.EmailRepository;
import com.example.emailassistant.repository.UserRepository;

@Service
public class EmailService {
    private final EmailRepository emailRepository;
    private final UserRepository userRepository;

    public EmailService(EmailRepository emailRepository, UserRepository userRepository) {
        this.emailRepository = emailRepository;
        this.userRepository = userRepository;
    }

    public Email saveEmail(Long userId,Email email) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        email.setUser(user);
        return emailRepository.save(email);
    }

    public List<Email> getEmailsByUserId(Long userId) {
        return emailRepository.findByUserId(userId);
    }

    public Email updateEmail(Long emailId, Email updatedEmail) {
        Email existingEmail = emailRepository.findById(emailId)
                .orElseThrow(() -> new RuntimeException("Email not found"));
        existingEmail.setSubject(updatedEmail.getSubject());
        existingEmail.setBody(updatedEmail.getBody());
        existingEmail.setSender(updatedEmail.getSender());
        existingEmail.setReceivedAt(updatedEmail.getReceivedAt());
        existingEmail.setCategory(updatedEmail.getCategory());
        existingEmail.setRead(updatedEmail.isRead());
        existingEmail.setImportant(updatedEmail.isImportant());
        return emailRepository.save(existingEmail);
    }

    public void deleteEmail(Long emailId) {
        Email email = emailRepository.findById(emailId)
                .orElseThrow(() -> new RuntimeException("Email not found"));
        emailRepository.delete(email);
    }

    public List<Email> getEmailsByUserIdAndCategory(Long userId, String category) {
        return emailRepository.findByUserIdAndCategory(userId, category);
    }

    public List<Email> getImportantEmailsByUserId(Long userId) {
        return emailRepository.findByUserIdAndIsImportantTrue(userId, true);
    }

    public List<Email> getUnreadEmailsByUserId(Long userId) {
        return emailRepository.findByUserIdAndIsReadFalse(userId, false);
    }

    public Email updateReadStatus(Long emailId, boolean isRead) {
        Email existingEmail = emailRepository.findById(emailId)
                .orElseThrow(() -> new RuntimeException("Email not found"));
        existingEmail.setRead(isRead);
        return emailRepository.save(existingEmail);
    }

    public Email updateImportantStatus(Long emailId, boolean isImportant) {
        Email existingEmail = emailRepository.findById(emailId)
                .orElseThrow(() -> new RuntimeException("Email not found"));
        existingEmail.setImportant(isImportant);
        return emailRepository.save(existingEmail);
    }

    public List<Email> searchEmails(Long userId, String keyword) {
        return emailRepository.findByUserIdAndSubjectContainingIgnoreCaseOrUserIdAndBodyContainingIgnoreCase(userId, keyword, userId, keyword);
    }
}
