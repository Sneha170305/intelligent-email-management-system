package com.example.emailassistant.controller;
import java.util.List;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import com.example.emailassistant.service.EmailService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import com.example.emailassistant.dto.EmailResponseDTO;
import com.example.emailassistant.dto.EmailRequestDTO;
import jakarta.validation.Valid;

@RestController 
@RequestMapping("/emails")
public class EmailController {
    private final EmailService emailService;
    public EmailController(EmailService emailService) {
        this.emailService = emailService;
    }

    @PostMapping("/user/{userId}")
    public ResponseEntity<EmailResponseDTO> saveEmail(@PathVariable Long userId,@Valid @RequestBody EmailRequestDTO request) {
        EmailResponseDTO savedEmail = emailService.saveEmail(userId, request);
        return new ResponseEntity<>(savedEmail, HttpStatus.CREATED);
    }
    
    @GetMapping("/user/{userId}")
    public List<EmailResponseDTO> getEmailsByUserId(@PathVariable Long userId) {
        return emailService.getEmailsByUserId(userId);
    }

    @PutMapping("/{emailId}")
    public EmailResponseDTO updateEmail(@PathVariable Long emailId,@Valid @RequestBody EmailRequestDTO request) {
        return emailService.updateEmail(emailId, request);
    }

    @DeleteMapping ("/{emailId}")
    public ResponseEntity<Void> deleteEmail(@PathVariable Long emailId) {
        emailService.deleteEmail(emailId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/user/{userId}/category")
    public List<EmailResponseDTO> getEmailsByUserIdAndCategory(@PathVariable Long userId, @RequestParam String category) {
        return emailService.getEmailsByUserIdAndCategory(userId, category);
    }

    @GetMapping("/user/{userId}/important")
    List<EmailResponseDTO> getImportantEmailsByUserId(@PathVariable Long userId) {
        return emailService.getImportantEmailsByUserId(userId);
    }

    @GetMapping("/user/{userId}/unread")
    List<EmailResponseDTO> getUnreadEmailsByUserId(@PathVariable Long userId) {
        return emailService.getUnreadEmailsByUserId(userId);
    }

    @PatchMapping("/{emailId}/isRead")
    public EmailResponseDTO updateReadStatus(@PathVariable Long emailId, @RequestParam boolean isRead) {
        return emailService.updateReadStatus(emailId, isRead);
    }

    @PatchMapping ("/{emailId}/isImportant")
    public EmailResponseDTO updateImportantStatus(@PathVariable Long emailId, @RequestParam boolean isImportant) {
        return emailService.updateImportantStatus(emailId, isImportant);
    }

    @GetMapping("/user/{userId}/search")
    public List<EmailResponseDTO> searchEmails(@PathVariable Long userId, @RequestParam String query) {
        return emailService.searchEmails(userId, query);
    }

    @GetMapping("/user/{userId}/search/sender")
    public List<EmailResponseDTO> searchBySender(@PathVariable Long userId, @RequestParam String sender) {
        return emailService.searchBySender(userId, sender);
    }

}
