package com.example.backend.models;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
public class UserActivity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private User user;

    @ManyToOne
    private SystemRecommendation activity;

    private boolean done = false;

    private LocalDateTime completedAt;

    private int suggestedPoints; // <-- додај го ова поле



    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public SystemRecommendation getActivity() {
        return activity;
    }

    public void setActivity(SystemRecommendation activity) {
        this.activity = activity;
    }

    public boolean isDone() {
        return done;
    }

    public void setDone(boolean done) {
        this.done = done;
    }

    public LocalDateTime getCompletedAt() {
        return completedAt;
    }

    public void setCompletedAt(LocalDateTime completedAt) {
        this.completedAt = completedAt;
    }
    public int getSuggestedPoints() {
        return suggestedPoints;
    }

    public void setSuggestedPoints(int suggestedPoints) {
        this.suggestedPoints = suggestedPoints;
    }
}
