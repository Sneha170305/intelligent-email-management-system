package com.example.emailassistant.controller;
import java.util.List;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import com.example.emailassistant.service.EmailService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.example.emailassistant.entity.Email;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PutMapping;






@RestController 
@RequestMapping("/emails")
public class EmailController {
    private final EmailService emailService;
    public EmailController(EmailService emailService) {
        this.emailService = emailService;
    }

    @PostMapping("/user/{userId}")
    public Email saveEmail(@PathVariable Long userId, @RequestBody Email email) {
        return emailService.saveEmail(userId, email);
    }
    
    @GetMapping("/user/{userId}")
    public List<Email> getEmailsByUserId(@PathVariable Long userId) {
        return emailService.getEmailsByUserId(userId);
    }

    @PutMapping("/{emailId}")
    public Email updateEmail(@PathVariable Long emailId, @RequestBody Email email) {
        return emailService.updateEmail(emailId, email);
    }

    @DeleteMapping ("/{emailId}")
    public String deleteEmail(@PathVariable Long emailId) {
        emailService.deleteEmail(emailId);
        return "Email deleted.";
    }

    @GetMapping("/user/{userId}/category")
    public List<Email> getEmailsByUserIdAndCategory(@PathVariable Long userId, @RequestParam String category) {
        return emailService.getEmailsByUserIdAndCategory(userId, category);
    }

    @GetMapping("/user/{userId}/important")
    List<Email> getImportantEmailsByUserId(@PathVariable Long userId) {
        return emailService.getImportantEmailsByUserId(userId);
    }

    @GetMapping("/user/{userId}/unread")
    List<Email> getUnreadEmailsByUserId(@PathVariable Long userId) {
        return emailService.getUnreadEmailsByUserId(userId);
    }

    @PatchMapping("/{emailId}/isRead")
    public Email updateReadStatus(@PathVariable Long emailId, @RequestParam boolean isRead) {
        return emailService.updateReadStatus(emailId, isRead);
    }

    @PatchMapping ("/{emailId}/isImportant")
    public Email updateImportantStatus(@PathVariable Long emailId, @RequestParam boolean isImportant) {
        return emailService.updateImportantStatus(emailId, isImportant);
    }

    @GetMapping("/user/{userId}/search")
    public List<Email> searchEmails(@PathVariable Long userId, @RequestParam String query) {
        return emailService.searchEmails(userId, query);
    }

}
