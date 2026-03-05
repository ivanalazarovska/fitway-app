package com.example.backend.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "system_recipe_recommendation")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class SystemRecipeRecommendation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String goal;           // "Lose weight", "Build muscle" итн.
    private String recipe_name;     // Името на рецептот
    private Integer calories; // Поени ако сакаш да додадеш (опционално)



    // --- Getters ---
    public Long getId() {
        return id;
    }

    public String getGoal() {
        return goal;
    }

    public String getRecipeName() {
        return recipe_name;
    }

    public Integer getCalories() {
        return calories;
    }

    // --- Setters ---
    public void setId(Long id) {
        this.id = id;
    }

    public void setGoal(String goal) {
        this.goal = goal;
    }

    public void setRecipeName(String recipeName) {
        this.recipe_name = recipeName;
    }

    public void setCalories(Integer calories) {
        this.calories = calories;
    }

}
