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
}
