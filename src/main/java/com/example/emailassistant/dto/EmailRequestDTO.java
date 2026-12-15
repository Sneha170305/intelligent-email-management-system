package com.example.emailassistant.dto;
import java.time.LocalDateTime;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
public class EmailRequestDTO {
    @Size(max = 100, message = "Subject must not exceed 100 characters")
    private String subject;
    @NotBlank(message = "Sender is required")
    @Email(message = "Sender should be a valid email address")
    @Size(max = 100, message = "Sender must not exceed 100 characters")
    private String sender;
    @Size(max = 255, message = "Body must not exceed 255 characters")
    private String body;
    @NotNull(message = "Received at is required")
    @PastOrPresent(message = "Received at must be a past or present date")
    private LocalDateTime receivedAt;
    @Size(max = 50, message = "Category must not exceed 50 characters")
    @NotBlank(message = "Category is required")
    private String category;
    private boolean isRead;
    private boolean isImportant;

    public EmailRequestDTO(){
    }

    public String getSubject() {
        return subject;
    }
    public void setSubject(String subject) {
        this.subject = subject;
    }
    public String getSender() {
        return sender;
    }
    public void setSender(String sender) {
        this.sender = sender;
    }
    public String getBody() {
        return body;
    }
    public void setBody(String body) {
        this.body = body;
    }
    public LocalDateTime getReceivedAt() {
        return receivedAt;
    }
    public void setReceivedAt(LocalDateTime receivedAt) {
        this.receivedAt = receivedAt;
    }
    public String getCategory() {
        return category;
    }
    public void setCategory(String category) {
        this.category = category;
    }
    @JsonProperty("isRead")
    public boolean isRead() {
        return isRead;
    }
    @JsonProperty("isRead")
    public void setRead(boolean isRead) {
        this.isRead = isRead;
    }
    @JsonProperty("isImportant")
    public boolean isImportant() {
        return isImportant;
    }
    @JsonProperty("isImportant")
    public void setImportant(boolean isImportant) {
        this.isImportant = isImportant;
    }
}
