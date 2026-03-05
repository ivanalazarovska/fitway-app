package com.example.backend.models.dto;


public class RecipeDTO {

    private Long id;
    private String title;
    private String description;
    private String ingredients;
    private String instructions;
    private String recommendedByUsername; // Само корисничкото име
    private Long likes;

    // ----- Конструктори -----
    public RecipeDTO() {}

    public RecipeDTO(Long id, String title, String description, String ingredients,
                     String instructions, String recommendedByUsername, Long likes) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.ingredients = ingredients;
        this.instructions = instructions;
        this.recommendedByUsername = recommendedByUsername;
        this.likes = likes;
    }

    // ----- Getters & Setters -----
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getIngredients() { return ingredients; }
    public void setIngredients(String ingredients) { this.ingredients = ingredients; }

    public String getInstructions() { return instructions; }
    public void setInstructions(String instructions) { this.instructions = instructions; }

    public String getRecommendedByUsername() { return recommendedByUsername; }
    public void setRecommendedByUsername(String recommendedByUsername) { this.recommendedByUsername = recommendedByUsername; }

    public Long getLikes() { return likes; }
    public void setLikes(Long likes) { this.likes = likes; }
}
