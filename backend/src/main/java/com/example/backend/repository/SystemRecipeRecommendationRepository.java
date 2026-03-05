package com.example.backend.repository;

import com.example.backend.models.SystemRecipeRecommendation;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SystemRecipeRecommendationRepository extends JpaRepository<SystemRecipeRecommendation, Long> {

    List<SystemRecipeRecommendation> findByGoal(String goal);

}
