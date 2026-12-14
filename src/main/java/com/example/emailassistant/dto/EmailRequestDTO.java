package com.example.emailassistant.dto;
import java.time.LocalDateTime;
import com.fasterxml.jackson.annotation.JsonProperty;
public class EmailRequestDTO {
    private String subject;
    private String sender;
    private String body;
    private LocalDateTime receivedAt;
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
