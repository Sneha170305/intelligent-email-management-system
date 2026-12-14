package com.example.emailassistant.service;
import org.springframework.stereotype.Service;
import java.util.List;
import com.example.emailassistant.entity.Email;
import com.example.emailassistant.entity.User;
import com.example.emailassistant.repository.EmailRepository;
import com.example.emailassistant.repository.UserRepository;
import com.example.emailassistant.exception.ResourceNotFoundException;
import com.example.emailassistant.dto.EmailResponseDTO;
import com.example.emailassistant.dto.EmailRequestDTO;

@Service
public class EmailService {
    private final EmailRepository emailRepository;
    private final UserRepository userRepository;

    public EmailService(EmailRepository emailRepository, UserRepository userRepository) {
        this.emailRepository = emailRepository;
        this.userRepository = userRepository;
    }
    public EmailResponseDTO mapToResponseDTO(Email email) {
        return new EmailResponseDTO(
                email.getId(),
                email.getSubject(),
                email.getSender(),
                email.getBody(),
                email.getReceivedAt(),
                email.getCategory(),
                email.isRead(),
                email.isImportant(),
                email.getUser().getId()
        );
    }
    private Email getEmailById(Long emailId) {
        return emailRepository.findById(emailId)
                .orElseThrow(() -> new ResourceNotFoundException(
        "Email not found with ID: " + emailId));
    }

    public EmailResponseDTO saveEmail(Long userId, EmailRequestDTO request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException(
        "User not found with ID: " + userId));
        Email email =new Email(
            request.getSubject(),
            request.getSender(), 
            request.getBody(), 
            request.getReceivedAt(), 
            request.getCategory(), 
            request.isRead(), 
            request.isImportant(), 
            user);

        Email savedEmail = emailRepository.save(email);    
        return mapToResponseDTO(savedEmail);
    }

    public List<EmailResponseDTO> getEmailsByUserId(Long userId) {
        return emailRepository.findByUserId(userId)
                .stream()
                .map(this::mapToResponseDTO)
                .toList();
    }

    public EmailResponseDTO updateEmail(Long emailId, EmailRequestDTO request) {
        Email existingEmail=getEmailById(emailId);
        existingEmail.setSubject(request.getSubject());
        existingEmail.setSender(request.getSender());
        existingEmail.setBody(request.getBody());
        existingEmail.setReceivedAt(request.getReceivedAt());
        existingEmail.setCategory(request.getCategory());
        existingEmail.setRead(request.isRead());
        existingEmail.setImportant(request.isImportant());
        return mapToResponseDTO(emailRepository.save(existingEmail));
    }

    public void deleteEmail(Long emailId) {
        Email email = getEmailById(emailId);
        emailRepository.delete(email);
    }

    public List<EmailResponseDTO> getEmailsByUserIdAndCategory(Long userId, String category) {
        return emailRepository.findByUserIdAndCategory(userId, category)
                .stream()
                .map(this::mapToResponseDTO)
                .toList();
    }

    public List<EmailResponseDTO> getImportantEmailsByUserId(Long userId) {
        return emailRepository.findByUserIdAndIsImportantTrue(userId, true)
                .stream()
                .map(this::mapToResponseDTO)
                .toList();
    }

    public List<EmailResponseDTO> getUnreadEmailsByUserId(Long userId) {
        return emailRepository.findByUserIdAndIsReadFalse(userId, false)
                .stream()
                .map(this::mapToResponseDTO)
                .toList();
    }

    public EmailResponseDTO updateReadStatus(Long emailId, boolean isRead) {
        Email existingEmail=getEmailById(emailId);
        existingEmail.setRead(isRead);
        return mapToResponseDTO(emailRepository.save(existingEmail));
    }

    public EmailResponseDTO updateImportantStatus(Long emailId, boolean isImportant) {
        Email existingEmail=getEmailById(emailId);
        existingEmail.setImportant(isImportant);
        return mapToResponseDTO(emailRepository.save(existingEmail));
    }

    public List<EmailResponseDTO> searchEmails(Long userId, String keyword) {
        return emailRepository.findByUserIdAndSubjectContainingIgnoreCaseOrUserIdAndBodyContainingIgnoreCase(userId, keyword, userId, keyword)
                .stream()
                .map(this::mapToResponseDTO)
                .toList();
    }

    public List<EmailResponseDTO> searchBySender(
        Long userId, String keyword) {
        return emailRepository
            .findByUserIdAndSenderContainingIgnoreCase(userId, keyword)
            .stream()
            .map(this::mapToResponseDTO)
            .toList();
    }

}
