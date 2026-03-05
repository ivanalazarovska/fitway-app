package com.example.backend.models.dto;

public class UserLeaderboardDTO {
    private String username;
    private Integer totalPoints;

    public UserLeaderboardDTO(String username, Integer totalPoints) {
        this.username = username;
        this.totalPoints = totalPoints;
    }

    public String getUsername() {
        return username;
    }

    public Integer getTotalPoints() {
        return totalPoints;
    }
}
