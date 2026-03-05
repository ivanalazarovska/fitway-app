package com.example.backend.repository;


import com.example.backend.models.RecipeLike;
import com.example.backend.models.Recipe;
import com.example.backend.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RecipeLikeRepository extends JpaRepository<RecipeLike, Long> {
    Optional<RecipeLike> findByUserAndRecipe(User user, Recipe recipe);
    Long countByRecipe(Recipe recipe);
}
