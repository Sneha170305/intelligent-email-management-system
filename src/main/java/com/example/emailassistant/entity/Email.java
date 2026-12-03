package com.example.emailassistant.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.GenerationType;
import java.time.LocalDateTime;
import jakarta.persistence.JoinColumn;

@Entity
public class Email{
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String subject;
    private String body;
    private String sender;
    private LocalDateTime receivedAt;
    private String category;
    private boolean isRead;
    private boolean isImportant;

    @ManyToOne 
    @JoinColumn(name = "user_id")
    private User user;
    protected Email() {
    }

    //getters and setters
    public Long getId() {
        return id;
    }
    public String getSubject() {
        return subject;
    }
    public String getBody() {
        return body;
    }
    public String getSender() {
        return sender;
    }
    public LocalDateTime getReceivedAt() {
        return receivedAt;
    }
    public String getCategory() {
        return category;
    }
    public boolean isRead() {
        return isRead;
    }
    public boolean isImportant() {
        return isImportant;
    }
    public User getUser() {
        return user;
    }
    public void setSubject(String subject) {
        this.subject = subject;
    }   
    public void setBody(String body) {
        this.body = body;
    }
    public void setSender(String sender) {
        this.sender = sender;
    }
    public void setReceivedAt(LocalDateTime receivedAt) {
        this.receivedAt = receivedAt;
    }
    public void setCategory(String category) {
        this.category = category;
    }
    public void setRead(boolean isRead) {
        this.isRead = isRead;
    }
    public void setImportant(boolean isImportant) {
        this.isImportant = isImportant;
    }
    public void setUser(User user) {
        this.user = user;
    }
    public Email(String subject, String body, String sender, LocalDateTime receivedAt, String category, boolean isRead, boolean isImportant, User user) {
        this.subject = subject;
        this.body = body;
        this.sender = sender;
        this.receivedAt = receivedAt;
        this.category = category;
        this.isRead = isRead;
        this.isImportant = isImportant;
        this.user = user;
    }
}