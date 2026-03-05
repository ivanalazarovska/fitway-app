package com.example.backend.service;

import com.example.backend.models.Recipe;

import java.util.List;

public interface RecipeAIService {

    /**
     * Recommend recipes based on user activity.
     * If activityType is null or empty, returns default top 3 recipes.
     *
     * @param activityType the type of activity (e.g., running, gym, yoga)
     * @return list of recommended recipes
     */
    List<Recipe> recommendRecipes(String activityType);
}
