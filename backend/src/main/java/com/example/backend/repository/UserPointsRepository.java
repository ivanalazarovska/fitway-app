package com.example.backend.repository;

import com.example.backend.models.User;
import com.example.backend.models.UserPoints;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface UserPointsRepository extends JpaRepository<UserPoints, Integer> {
    @Query("SELECT COALESCE(SUM(up.points),0) FROM UserPoints up WHERE up.user.id = :userId")
    Integer getTotalPointsByUserId(@Param("userId") Long userId);
    List<UserPoints> findByUser(User user);
    @Query("SELECT up.user.username, SUM(up.points) as totalPoints " +
            "FROM UserPoints up " +
            "WHERE up.date BETWEEN :start AND :end " +
            "GROUP BY up.user.username " +
            "ORDER BY totalPoints DESC")
    List<Object[]> findWeeklyPoints(@Param("start") LocalDateTime start,
                                    @Param("end") LocalDateTime end);

}

