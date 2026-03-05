package com.example.backend.repository;

import com.example.backend.models.SystemRecommendation;
import com.example.backend.models.User;
import com.example.backend.models.UserActivity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserActivityRepository extends JpaRepository<UserActivity, Long> {
    List<UserActivity> findByUserAndDoneTrue(User user);
    Optional<UserActivity> findByUserAndActivity(User user, SystemRecommendation activity);
}

