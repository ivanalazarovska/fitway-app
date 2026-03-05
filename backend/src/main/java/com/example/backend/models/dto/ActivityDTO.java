package com.example.backend.models.dto;

import com.example.backend.models.ActivityComment;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ActivityDTO {

    private Long id;
    private String name;
    private Integer duration;
    private Integer caloriesBurned;
    private LocalDateTime date;
    private String description;
    private Integer points;
    private String username;
    private Integer likes = 0;
    private List<ActivityCommentDTO> comments = new ArrayList<>();




    public Integer getLikes() {
        return likes;
    }

    public void setLikes(Integer likes) {
        this.likes = likes;
    }

    public List<ActivityCommentDTO> getComments() {
        return comments;
    }

    public void setComments(List<ActivityCommentDTO> comments) {
        this.comments = comments;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    public Integer getCaloriesBurned() {
        return caloriesBurned;
    }

    public void setCaloriesBurned(Integer caloriesBurned) {
        this.caloriesBurned = caloriesBurned;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getPoints() {
        return points;
    }

    public void setPoints(Integer points) {
        this.points = points;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}

