package com.example.backend.repository;

import com.example.backend.models.Badge;
import com.example.backend.models.User;
import com.example.backend.models.UserBadge;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface UserBadgeRepository extends JpaRepository<UserBadge, Long> {

    @Modifying
    @Transactional
    @Query(
            value = "INSERT INTO user_badges (user_id, badge_id, earned_at) " +
                    "SELECT :userId, :badgeId, NOW() " +
                    "WHERE NOT EXISTS (" +
                    "   SELECT 1 FROM user_badges ub " +
                    "   WHERE ub.user_id = :userId AND ub.badge_id = :badgeId" +
                    ")",
            nativeQuery = true
    )
    void insertBadgeIfNotExists(@Param("userId") Long userId, @Param("badgeId") Long badgeId);

    @Query("SELECT ub FROM UserBadge ub WHERE ub.user.id = :userId")
    List<UserBadge> findByUserId(@Param("userId") Long userId);

}