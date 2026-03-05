package com.example.backend.service.impl;

import com.example.backend.models.*;
import com.example.backend.models.dto.ActivityCommentDTO;
import com.example.backend.models.dto.ActivityDTO;
import com.example.backend.repository.*;
import com.example.backend.service.ActivityService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class ActivityServiceImpl implements ActivityService {

    @Autowired
    private ActivityRepository activityRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserPointsRepository userPointsRepository;

    @Autowired
    private BadgeRepository badgeRepository;

    @Autowired
    private UserBadgeRepository userBadgeRepository;

    @Autowired
    private ActivityCommentRepository activityCommentRepository;

    @Autowired
    private SystemRecommendationRepository recommendationRepository;

    @Autowired
    private UserActivityRepository userActivityRepository;

    @Autowired
    private UserServiceImpl userService;

    @Override
    @Transactional
    public Map<String, Object> addActivity(Long userId, String name, Integer duration, String description) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));


        Activity activity = new Activity();
        activity.setUser(user);
        activity.setName(name);
        activity.setDuration(duration);
        activity.setCaloriesBurned(calculateCalories(name, duration));
        activity.setDate(LocalDateTime.now());
        activity.setDescription(description);
        Activity savedActivity = activityRepository.save(activity);


        int points = calculatePoints(savedActivity);
        UserPoints userPoints = new UserPoints();
        userPoints.setUser(user);
        userPoints.setActivity(savedActivity);
        userPoints.setPoints(points);
        userPoints.setDate(LocalDateTime.now());
        userPointsRepository.save(userPoints);


        List<Badge> newlyEarned = userService.awardBadgesForUser(user);

        Map<String, Object> response = new HashMap<>();
        response.put("activity", toDTO(savedActivity));
        response.put("newBadges", newlyEarned);

        return response;
    }


    @Override
    @Transactional
    public Map<String, Object> completeActivity(Long userId, Integer earnedPoints) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Зачувај нови поени
        UserPoints userPoints = new UserPoints();
        userPoints.setUser(user);
        userPoints.setPoints(earnedPoints);
        userPoints.setDate(LocalDateTime.now());
        userPointsRepository.save(userPoints);

        // Земи totalPoints од база
        int totalPoints = userPointsRepository.findByUser(user)
                .stream()
                .mapToInt(UserPoints::getPoints)
                .sum();

        // Додели badges без save на user
        List<Badge> newlyEarned = userService.awardBadgesForUser(user);

        Map<String, Object> response = new HashMap<>();
        response.put("earnedPoints", earnedPoints);
        response.put("currentPoints", totalPoints);
        response.put("newBadges", newlyEarned);

        return response;
    }


    @Override
    public List<ActivityDTO> getAllActivities(Long userId) {
        return activityRepository.findByUserId(userId)
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public Integer getTotalPoints(Long userId) {
        return userPointsRepository.getTotalPointsByUserId(userId);
    }

    @Override
    @Transactional
    public void deleteActivity(Long activityId) {
        Activity activity = activityRepository.findById(activityId)
                .orElseThrow(() -> new RuntimeException("Activity not found"));
        User user = activity.getUser();

        // Ручно раскинување на релации
        if (activity.getPoints() != null) {
            activity.getPoints().forEach(up -> up.setActivity(null));
            activity.getPoints().clear();
        }

        if (activity.getComments() != null) {
            activity.getComments().forEach(c -> c.setActivity(null));
            activity.getComments().clear();
        }

        // Save пред delete за да се отстранат transient референциите
        activityRepository.save(activity);

        // Сега безбедно бришење на Activity
        activityRepository.delete(activity);

        // Пресметка на badges
        recalculateBadges(user);
    }




    private void recalculateBadges(User user) {
        int totalPoints = userPointsRepository.findByUser(user)
                .stream()
                .mapToInt(UserPoints::getPoints)
                .sum();

        List<UserBadge> userBadges = userBadgeRepository.findByUserId(user.getId());

        for (UserBadge ub : userBadges) {
            if (totalPoints < ub.getBadge().getPointsThreshold()) {
                userBadgeRepository.delete(ub);
            }
        }
    }


    @Override
    public void likeActivity(Long activityId) {
        Activity activity = activityRepository.findById(activityId)
                .orElseThrow(() -> new RuntimeException("Activity not found"));
        activity.setLikes(activity.getLikes() + 1);
        activityRepository.save(activity);
    }

    @Override
    public ActivityDTO addComment(Long activityId, Long userId, String commentText) {
        Activity activity = activityRepository.findById(activityId)
                .orElseThrow(() -> new RuntimeException("Activity not found"));
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        ActivityComment comment = new ActivityComment();
        comment.setUser(user);
        comment.setText(commentText);
        comment.setActivity(activity);
        comment.setDate(LocalDateTime.now());

        activityCommentRepository.save(comment);

        return toDTO(activityRepository.findById(activityId).get());
    }

    private ActivityDTO toDTO(Activity activity) {
        ActivityDTO dto = new ActivityDTO();
        dto.setId(activity.getId());
        dto.setName(activity.getName());
        dto.setDuration(activity.getDuration());
        dto.setCaloriesBurned(activity.getCaloriesBurned());
        dto.setDate(activity.getDate());
        dto.setDescription(activity.getDescription());
        dto.setPoints(calculatePoints(activity));
        dto.setUsername(activity.getUser() != null ? activity.getUser().getUsername() : "Unknown");
        dto.setLikes(activity.getLikes());

        dto.setComments(activity.getComments().stream()
                .map(c -> new ActivityCommentDTO(
                        c.getId(),
                        c.getText(),
                        c.getUser() != null ? c.getUser().getUsername() : "Unknown",
                        c.getDate()
                ))
                .collect(Collectors.toList()));

        return dto;
    }

    private Integer calculatePoints(Activity activity) {
        int points = 0;
        if (activity.getDuration() != null) points += activity.getDuration() / 10;
        if (activity.getCaloriesBurned() != null) points += activity.getCaloriesBurned() / 50;
        return points;
    }

    private Integer calculateCalories(String name, Integer duration) {
        if (duration == null) return 0;
        int met = switch (name.toLowerCase()) {
            case "jogging" -> 10;
            case "yoga" -> 3;
            case "cycling" -> 8;
            default -> 5;
        };
        return duration * met;
    }

    @Override
    public ActivityDTO likeActivityAndReturn(Long activityId, Long userId) {
        Activity activity = activityRepository.findById(activityId)
                .orElseThrow(() -> new RuntimeException("Activity not found"));
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!activity.getLikedUsers().contains(user)) {
            activity.getLikedUsers().add(user);
            activity.setLikes(activity.getLikes() + 1);
            activityRepository.save(activity);
        }

        return toDTO(activity);
    }


    @Override
    public List<String> getRecommendedActivities(Long userId) {
        User user = userRepository.findById(userId).orElseThrow();
        return recommendationRepository.findByGoal(user.getGoal())
                .stream()
                .map(SystemRecommendation::getActivity)
                .collect(Collectors.toList());
    }



}
