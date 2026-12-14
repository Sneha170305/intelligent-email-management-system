package com.example.emailassistant.dto;
import java.time.LocalDateTime;
import com.fasterxml.jackson.annotation.JsonProperty;
public class EmailResponseDTO {
    private final Long id;
    private final String subject;
    private final String sender;
    private final String body;
    private final LocalDateTime receivedAt;
    private final String category;
    private final boolean isRead;
    private final boolean isImportant;
    private final Long userId;

    public EmailResponseDTO(Long id, String subject, String sender, String body, LocalDateTime receivedAt, String category, boolean isRead, boolean isImportant, Long userId) {
        this.id = id;
        this.subject = subject;
        this.sender = sender;
        this.body = body;
        this.receivedAt = receivedAt;
        this.category = category;
        this.isRead = isRead;
        this.isImportant = isImportant;
        this.userId = userId;
    }

    public Long getId() {
        return id;
    }
    public String getSubject() {
        return subject;
    }
    public String getSender() {
        return sender;
    }
    public String getBody() {
        return body;
    }
    public LocalDateTime getReceivedAt() {
        return receivedAt;
    }
    public String getCategory() {
        return category;
    }
    @JsonProperty("isRead")
    public boolean isRead() {
        return isRead;
    }
    @JsonProperty("isImportant")
    public boolean isImportant() {
        return isImportant;
    }
    public Long getUserId() {
        return userId;
    }
}
