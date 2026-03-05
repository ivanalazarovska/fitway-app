package com.example.backend.models.dto;

import java.util.List;

public class UserProfileDTO {
    private Long id;
    private String fullName;
    private String email;
    private String profileImage;
    private int totalPoints;
    private int totalRecipes;
    private int totalLikesReceived;
    private List<String> recentActivities;
    private String goal;
    private long recipeCount;


    public long getRecipeCount() { return recipeCount; }
    public void setRecipeCount(long recipeCount) { this.recipeCount = recipeCount; }

    public String getGoal() { return goal; }
    public void setGoal(String goal) { this.goal = goal; }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getProfileImage() { return profileImage; }
    public void setProfileImage(String profileImage) { this.profileImage = profileImage; }

    public int getTotalPoints() { return totalPoints; }
    public void setTotalPoints(int totalPoints) { this.totalPoints = totalPoints; }

    public int getTotalRecipes() { return totalRecipes; }
    public void setTotalRecipes(int totalRecipes) { this.totalRecipes = totalRecipes; }

    public int getTotalLikesReceived() { return totalLikesReceived; }
    public void setTotalLikesReceived(int totalLikesReceived) { this.totalLikesReceived = totalLikesReceived; }

    public List<String> getRecentActivities() { return recentActivities; }
    public void setRecentActivities(List<String> recentActivities) { this.recentActivities = recentActivities; }
}
