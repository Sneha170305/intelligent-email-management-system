package com.example.emailassistant.controller;
import java.util.List;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import com.example.emailassistant.service.EmailService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.example.emailassistant.entity.Email;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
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
    
}
