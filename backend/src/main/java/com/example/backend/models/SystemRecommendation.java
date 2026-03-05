package com.example.backend.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class SystemRecommendation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String goal;       // "lose weight", "build muscle" итн.
    private String activity;   // опис на активноста
    private int suggestedPoints; // опционално: колку поени носи

    // --- Get методи ---
    public Long getId() {
        return id;
    }

    public String getGoal() {
        return goal;
    }

    public String getActivity() {
        return activity;
    }

    public int getSuggestedPoints() {
        return suggestedPoints;
    }

    // --- Set методи ---
    public void setId(Long id) {
        this.id = id;
    }

    public void setGoal(String goal) {
        this.goal = goal;
    }

    public void setActivity(String activity) {
        this.activity = activity;
    }

    public void setSuggestedPoints(int suggestedPoints) {
        this.suggestedPoints = suggestedPoints;
    }
}
