package com.example.backend.repository;

import com.example.backend.models.SystemRecommendation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SystemRecommendationRepository extends JpaRepository<SystemRecommendation, Long> {
    List<SystemRecommendation> findByGoal(String goal);
    @Query("SELECT sr.suggestedPoints FROM SystemRecommendation sr WHERE sr.goal = :goal")
    Integer findPointsByGoal(@Param("goal") String goal);
}
