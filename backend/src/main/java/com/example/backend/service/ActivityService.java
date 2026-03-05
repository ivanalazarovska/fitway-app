package com.example.backend.service;

import java.util.List;
import java.util.Map;


import com.example.backend.models.Badge;
import com.example.backend.models.User;
import com.example.backend.models.dto.ActivityDTO;

public interface ActivityService {
    Map<String, Object> addActivity(Long userId, String name, Integer duration, String description);
    List<ActivityDTO> getAllActivities(Long userId);
    Integer getTotalPoints(Long userId);
    void deleteActivity(Long activityId);
    void likeActivity(Long activityId);
    ActivityDTO addComment(Long activityId, Long userId, String commentText);
    ActivityDTO likeActivityAndReturn(Long activityId, Long userId);
    List<String> getRecommendedActivities(Long userId);
    Map<String, Object> completeActivity(Long userId, Integer earnedPoints);


}
