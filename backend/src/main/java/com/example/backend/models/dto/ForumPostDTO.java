package com.example.backend.models.dto;


import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@NoArgsConstructor
public class ForumPostDTO {
    private Long id;
    private String title;
    private String content;
    private String username;
    private LocalDateTime createdAt;
    private List<ForumCommentDTO> comments;
    private boolean likedByCurrentUser;

    private int likesCount; // Optional
    private String userImage;
    public String getUserImage() {
        return userImage;
    }

    public void setUserImage(String userImage) {
        this.userImage = userImage;
    }


    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public List<ForumCommentDTO> getComments() { return comments; }
    public void setComments(List<ForumCommentDTO> comments) { this.comments = comments; }

    public int getLikesCount() { return likesCount; }
    public void setLikesCount(int likesCount) { this.likesCount = likesCount; }

    public boolean getlikedByCurrentUser(){return likedByCurrentUser;}
    public void setLikedByCurrentUser(boolean like){this.likedByCurrentUser=true;}


}
