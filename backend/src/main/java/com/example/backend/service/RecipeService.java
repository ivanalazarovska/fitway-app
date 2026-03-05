package com.example.backend.service;


import com.example.backend.models.Recipe;
import com.example.backend.models.SystemRecipeRecommendation;
import com.example.backend.models.User;
import com.example.backend.models.dto.RecipeDTO;

import java.util.List;

public interface RecipeService {

    Recipe createRecipe(String username, Recipe recipe);

    List<Recipe> getAllRecipes();

    Recipe getRecipeById(Long id);

    void deleteRecipe(Long recipeId);

    List<Recipe> getTrendingRecipes();

    void likeRecipe(String username, Long recipeId);

    Long getRecipeLikes(Long recipeId);

    RecipeDTO toDTO(Recipe recipe);

    User getUserByUsername(String username);

    Long getTotalLikesByUser(String username);


    List<SystemRecipeRecommendation> getRecommendedRecipes(Long userId);
}
