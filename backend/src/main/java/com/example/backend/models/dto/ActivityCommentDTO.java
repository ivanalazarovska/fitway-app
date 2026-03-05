package com.example.backend.models.dto;

import java.time.LocalDateTime;

public class ActivityCommentDTO {
    private Long id;
    private String text;
    private String username;
    private LocalDateTime date;

    // Constructors
    public ActivityCommentDTO() {}
    public ActivityCommentDTO(Long id, String text, String username, LocalDateTime date) {
        this.id = id;
        this.text = text;
        this.username = username;
        this.date = date;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getText() { return text; }
    public void setText(String text) { this.text = text; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public LocalDateTime getDate() { return date; }
    public void setDate(LocalDateTime date) { this.date = date; }
}
