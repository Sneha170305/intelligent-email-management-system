package com.example.emailassistant.service;
import org.springframework.stereotype.Service;
import com.example.emailassistant.entity.Email;
import com.example.emailassistant.entity.User;
import com.example.emailassistant.repository.EmailRepository;
import com.example.emailassistant.repository.UserRepository;
import com.example.emailassistant.exception.ResourceNotFoundException;
import com.example.emailassistant.dto.EmailResponseDTO;
import com.example.emailassistant.dto.EmailRequestDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
//PageRequest->Creates the Pageable object with the given page number, page size, and sorting information.
import java.util.Set;
import com.example.emailassistant.util.PaginationUtil;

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
    private static final Set<String> ALLOWED_SORT_FIELDS = Set.of("receivedAt", "category", "sender", "id", "subject");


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

    public Page<EmailResponseDTO> getEmailsByUserId(Long userId, int page ,int size,String sortBy, String sortDir) {
        Pageable pageable = PaginationUtil.createPageable(
        page, size, sortBy, sortDir,
        ALLOWED_SORT_FIELDS);
            return emailRepository.findByUserId(userId, pageable)
                .map(this::mapToResponseDTO);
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

    public Page<EmailResponseDTO> getEmailsByUserIdAndCategory(Long userId, String category,int page ,int size,String sortBy, String sortDir) {
        Pageable pageable = PaginationUtil.createPageable(
        page, size, sortBy, sortDir,
        ALLOWED_SORT_FIELDS);
        return emailRepository.findByUserIdAndCategory(userId, category, pageable)
                .map(this::mapToResponseDTO);
    }

    public Page<EmailResponseDTO> getImportantEmailsByUserId(Long userId, int page, int size, String sortBy, String sortDir) {
        Pageable pageable = PaginationUtil.createPageable(
        page, size, sortBy, sortDir,
        ALLOWED_SORT_FIELDS);
        return emailRepository.findByUserIdAndIsImportantTrue(userId, pageable)
                .map(this::mapToResponseDTO);
    }

    public Page<EmailResponseDTO> getUnreadEmailsByUserId(Long userId, int page, int size, String sortBy, String sortDir) {
        Pageable pageable = PaginationUtil.createPageable(
        page, size, sortBy, sortDir,
        ALLOWED_SORT_FIELDS);
        return emailRepository.findByUserIdAndIsReadFalse(userId, pageable )
                .map(this::mapToResponseDTO);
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

    public Page<EmailResponseDTO> searchEmails(Long userId, String keyword, int page, int size, String sortBy, String sortDir) {
        Pageable pageable = PaginationUtil.createPageable(page, size, sortBy, sortDir, ALLOWED_SORT_FIELDS);
        return emailRepository.findByUserIdAndSubjectContainingIgnoreCaseOrUserIdAndBodyContainingIgnoreCase(userId, keyword, userId, keyword, pageable)
                .map(this::mapToResponseDTO);
    }

    public Page<EmailResponseDTO> searchBySender(
        Long userId, String keyword, int page, int size, String sortBy, String sortDir) {
        Pageable pageable = PaginationUtil.createPageable(page, size, sortBy, sortDir, ALLOWED_SORT_FIELDS);
        return emailRepository
            .findByUserIdAndSenderContainingIgnoreCase(userId, keyword, pageable)
            .map(this::mapToResponseDTO);
    }

}
