package com.example.backend.service.impl;

import com.example.backend.models.Recipe;
import com.example.backend.repository.RecipeRepository;
import com.example.backend.service.RecipeAIService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class RecipeAIServiceImpl implements RecipeAIService {

    @Autowired
    private RecipeRepository recipeRepository;

    public List<Recipe> recommendRecipes(String activityType) {
        List<Recipe> allRecipes = recipeRepository.findAll();

        if (activityType == null || activityType.isEmpty()) {
            return allRecipes.stream().limit(3).collect(Collectors.toList());
        }

        return allRecipes.stream()
                .filter(r -> {
                    String text = (r.getTitle() + " " + r.getDescription()).toLowerCase();

                    switch (activityType.toLowerCase()) {
                        case "running":
                        case "cardio":
                            return text.matches(".*\\b(energy|protein|smoothie|banana|oat|endurance)\\b.*");
                        case "yoga":
                            return text.matches(".*\\b(light|detox|salad|vegan|calm|relax)\\b.*");
                        case "gym":
                            return text.matches(".*\\b(protein|muscle|meat|strength|chicken|eggs)\\b.*");
                        default:
                            return text.contains("healthy") || text.contains("balanced");
                    }
                })
                .limit(5)
                .collect(Collectors.toList());

    }
}
