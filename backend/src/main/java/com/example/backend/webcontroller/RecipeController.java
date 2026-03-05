package com.example.backend.webcontroller;

import com.example.backend.models.Recipe;
import com.example.backend.models.SystemRecipeRecommendation;
import com.example.backend.models.User;
import com.example.backend.models.dto.RecipeDTO;
import com.example.backend.repository.RecipeRepository;
import com.example.backend.repository.UserRepository;
import com.example.backend.service.RecipeService;
import com.example.backend.service.impl.RecipeAIServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/recipes")
@CrossOrigin(origins = "http://localhost:3000", allowCredentials = "true")
public class RecipeController {

    @Autowired
    private RecipeService recipeService;

    @Autowired
    private RecipeAIServiceImpl recipeAIService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RecipeRepository recipeRepository;

    // GET all recipes
    @GetMapping
    public List<RecipeDTO> getAllRecipes() {
        return recipeService.getAllRecipes().stream()
                .map(recipeService::toDTO)
                .collect(Collectors.toList());
    }

    // GET recipe by ID
    @GetMapping("/{id}")
    public RecipeDTO getRecipeById(@PathVariable Long id) {
        Recipe recipe = recipeService.getRecipeById(id);
        return recipeService.toDTO(recipe);
    }

    @PostMapping
    public RecipeDTO createRecipe(@RequestBody Map<String, Object> payload) {
        Long userId = Long.valueOf((Integer) payload.get("userId"));
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Recipe recipe = new Recipe();
        recipe.setTitle((String) payload.get("title"));
        recipe.setDescription((String) payload.get("description"));
        recipe.setIngredients((String) payload.get("ingredients"));
        recipe.setUser(user);

        Recipe saved = recipeRepository.save(recipe);
        return recipeService.toDTO(saved);
    }


    // DELETE recipe
    @DeleteMapping("/{recipeId}")
    public ResponseEntity<?> deleteRecipe(@PathVariable Long recipeId) {
        try {
            recipeService.deleteRecipe(recipeId); // нов метод во сервис без user
            return ResponseEntity.ok().build();
        } catch (RuntimeException ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
        }
    }

    // GET trending recipes (најмногу лајкувани)
    @GetMapping("/trending")
    public List<RecipeDTO> getTrendingRecipes() {
        return recipeService.getTrendingRecipes().stream()
                .map(recipeService::toDTO)
                .collect(Collectors.toList());
    }

    @PostMapping("/{id}/like")
    public void likeRecipe(@PathVariable Long id, @RequestBody Map<String, String> payload) {
        String username = payload.get("username");
        if (username == null || username.isEmpty()) {
            throw new RuntimeException("User not logged in!");
        }
        recipeService.likeRecipe(username, id);
    }


    // GET recipe likes count
    @GetMapping("/{id}/likes")
    public Long getLikes(@PathVariable Long id) {
        return recipeService.getRecipeLikes(id);
    }

    // GET AI-based recipe recommendations
    @GetMapping("/recommend")
    public List<RecipeDTO> recommendRecipes(@RequestParam(required = false) String activity) {
        return recipeAIService.recommendRecipes(activity).stream()
                .map(recipeService::toDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/{userId}/recommended-recipes")
    public List<SystemRecipeRecommendation> getUserRecommendedRecipes(@PathVariable Long userId) {
        return recipeService.getRecommendedRecipes(userId);
    }
}

