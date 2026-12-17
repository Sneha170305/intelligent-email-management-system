package com.example.emailassistant.controller;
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
import org.springframework.data.domain.Page;
import com.example.emailassistant.dto.PageResponseDTO;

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
    public PageResponseDTO<EmailResponseDTO> getEmailsByUserId(@PathVariable Long userId,
         @RequestParam(defaultValue = "0") int page,
         @RequestParam(defaultValue = "10") int size,
         @RequestParam(defaultValue = "receivedAt") String sortBy,
         @RequestParam(defaultValue = "desc") String sortDir) {
        Page<EmailResponseDTO> emailPage = emailService.getEmailsByUserId(userId, page, size, sortBy, sortDir);
        return new PageResponseDTO<>(emailPage);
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
    public PageResponseDTO<EmailResponseDTO> getEmailsByUserIdAndCategory(@PathVariable Long userId, @RequestParam String category,
         @RequestParam(defaultValue = "0") int page,
         @RequestParam(defaultValue = "10") int size,
         @RequestParam(defaultValue = "receivedAt") String sortBy,
         @RequestParam(defaultValue = "desc") String sortDir) {
        Page<EmailResponseDTO> emailPage = emailService.getEmailsByUserIdAndCategory(userId, category, page, size, sortBy, sortDir);
        return new PageResponseDTO<>(emailPage);
    }

    @GetMapping("/user/{userId}/important")
    PageResponseDTO<EmailResponseDTO> getImportantEmailsByUserId(@PathVariable Long userId,
         @RequestParam(defaultValue = "0") int page,
         @RequestParam(defaultValue = "10") int size,
         @RequestParam(defaultValue = "receivedAt") String sortBy,
         @RequestParam(defaultValue = "desc") String sortDir) {
        Page<EmailResponseDTO> emailPage = emailService.getImportantEmailsByUserId(userId, page, size, sortBy, sortDir);
        return new PageResponseDTO<>(emailPage);
    }

    @GetMapping("/user/{userId}/unread")
    PageResponseDTO<EmailResponseDTO> getUnreadEmailsByUserId(@PathVariable Long userId,
         @RequestParam(defaultValue = "0") int page,
         @RequestParam(defaultValue = "10") int size,
         @RequestParam(defaultValue = "receivedAt") String sortBy,
         @RequestParam(defaultValue = "desc") String sortDir) {
        Page<EmailResponseDTO> emailPage = emailService.getUnreadEmailsByUserId(userId, page, size, sortBy, sortDir);
        return new PageResponseDTO<>(emailPage);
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
    public PageResponseDTO<EmailResponseDTO> searchEmails(@PathVariable Long userId, @RequestParam String keyword,
         @RequestParam(defaultValue = "0") int page,
         @RequestParam(defaultValue = "10") int size,
         @RequestParam(defaultValue = "receivedAt") String sortBy,
         @RequestParam(defaultValue = "desc") String sortDir) {
        Page<EmailResponseDTO> emailPage = emailService.searchEmails(userId, keyword, page, size, sortBy, sortDir);
        return new PageResponseDTO<>(emailPage);
    }

    @GetMapping("/user/{userId}/search/sender")
    public PageResponseDTO<EmailResponseDTO> searchBySender(@PathVariable Long userId, @RequestParam String keyword,
         @RequestParam(defaultValue = "0") int page,
         @RequestParam(defaultValue = "10") int size,
         @RequestParam(defaultValue = "receivedAt") String sortBy,
         @RequestParam(defaultValue = "desc") String sortDir) {
        Page<EmailResponseDTO> emailPage = emailService.searchBySender(userId, keyword, page, size, sortBy, sortDir);
        return new PageResponseDTO<>(emailPage);
    }

}
