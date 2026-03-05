package com.example.backend.service.impl;

import com.example.backend.models.*;
import com.example.backend.models.dto.RecipeDTO;
import com.example.backend.repository.*;
import com.example.backend.service.RecipeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.xml.stream.events.Comment;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class RecipeServiceImpl implements RecipeService {

    @Autowired
    private RecipeRepository recipeRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RecipeLikeRepository recipeLikeRepository;

    @Autowired
    private SystemRecipeRecommendationRepository recipeRecommendationRepository;




    @Override
    public Recipe createRecipe(String username, Recipe recipe) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        recipe.setUser(user);
        return recipeRepository.save(recipe);
    }

    @Override
    public List<Recipe> getAllRecipes() {
        return recipeRepository.findAll();
    }


    @Override
    public Recipe getRecipeById(Long id) {
        return recipeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Recipe not found"));
    }

    public void deleteRecipe(Long recipeId) {
        Recipe recipe = getRecipeById(recipeId);
        recipeRepository.delete(recipe);
    }



    public List<Recipe> getTrendingRecipes() {
        return recipeRepository.findTop3ByOrderByLikesDesc();
    }

    public void likeRecipe(String username, Long recipeId) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Recipe recipe = recipeRepository.findById(recipeId)
                .orElseThrow(() -> new RuntimeException("Recipe not found"));

        Optional<RecipeLike> existingLike = recipeLikeRepository.findByUserAndRecipe(user, recipe);

        if (existingLike.isEmpty()) {
            RecipeLike like = new RecipeLike();
            like.setUser(user);
            like.setRecipe(recipe);
            like.setLikedAt(LocalDateTime.now());
            recipeLikeRepository.save(like);
        }
    }


    public Long getRecipeLikes(Long recipeId) {
        Recipe recipe = recipeRepository.findById(recipeId)
                .orElseThrow(() -> new RuntimeException("Recipe not found"));
        return recipeLikeRepository.countByRecipe(recipe);
    }


    public RecipeDTO toDTO(Recipe recipe) {
        Long likes = recipeLikeRepository.countByRecipe(recipe);
        String username = recipe.getUser() != null ? recipe.getUser().getUsername() : null;
        return new RecipeDTO(
                recipe.getId(),
                recipe.getTitle(),
                recipe.getDescription(),
                recipe.getIngredients(),
                recipe.getInstructions(),
                username,
                likes
        );
    }


    public User getUserByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElse(null);
    }
    public Long getTotalLikesByUser(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        List<Recipe> recipes = recipeRepository.findByUser(user);
        return recipes.stream()
                .mapToLong(r -> recipeLikeRepository.countByRecipe(r))
                .sum();
    }
    public List<SystemRecipeRecommendation> getRecommendedRecipes(Long userId) {
        User user = userRepository.findById(userId).orElseThrow();
        return recipeRecommendationRepository.findByGoal(user.getGoal());
    }

}

