package com.example.backend.repository;


import com.example.backend.models.Recipe;
import com.example.backend.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RecipeRepository extends JpaRepository<Recipe, Long> {
    List<Recipe> findTop3ByOrderByLikesDesc();

    int countByUser_Id(Long userId);

    long countByUser(User user);

    List<Recipe> findByUser(User user);




    @Query("SELECT COUNT(l) FROM RecipeLike l WHERE l.recipe.user.id = :userId")
    Integer getTotalLikesForUser(@Param("userId") Long userId);



}

