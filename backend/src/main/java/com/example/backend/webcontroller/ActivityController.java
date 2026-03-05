package com.example.backend.webcontroller;



import com.example.backend.models.*;
import com.example.backend.models.dto.ActivityDTO;
import com.example.backend.repository.SystemRecommendationRepository;
import com.example.backend.repository.UserActivityRepository;
import com.example.backend.repository.UserRepository;
import com.example.backend.service.ActivityService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/activities")
@CrossOrigin(origins = "http://localhost:3000", allowCredentials = "true")
public class ActivityController {

    @Autowired
    private ActivityService activityService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserActivityRepository userActivityRepository;

    @Autowired
    private SystemRecommendationRepository recommendationRepository;

    @PostMapping("/add")
    public ResponseEntity<Map<String, Object>> addActivity(@RequestBody Map<String, Object> payload) {
        Long userId = Long.parseLong(payload.get("userId").toString());
        String name = (String) payload.get("name");
        Integer duration = Integer.parseInt(payload.get("duration").toString());
        String description = (String) payload.get("description");

        Map<String, Object> response = activityService.addActivity(userId, name, duration, description);

        return ResponseEntity.ok(response);
    }




    @GetMapping
    public List<ActivityDTO> getAllActivities(@RequestParam Long userId) {
        return activityService.getAllActivities(userId);
    }

    @GetMapping("/points")
    public Integer getTotalPoints(@RequestParam Long userId) {
        return activityService.getTotalPoints(userId);
    }
    // --- Delete activity ---
    @DeleteMapping("/{activityId}")
    public void deleteActivity(@PathVariable Long activityId) {
        activityService.deleteActivity(activityId);
    }
    @GetMapping("/total-points/{userId}")
    public ResponseEntity<Integer> getTotalPoints1(@PathVariable Long userId) {
        int total = activityService.getTotalPoints(userId);
        return ResponseEntity.ok(total);
    }
    @PostMapping("/{id}/like")
    public ResponseEntity<ActivityDTO> likeActivity(@PathVariable Long id, @RequestParam Long userId) {
        ActivityDTO updated = activityService.likeActivityAndReturn(id, userId);
        return ResponseEntity.ok(updated);
    }


    @PostMapping("/{id}/comment")
    public ResponseEntity<ActivityDTO> addComment(
            @PathVariable Long id,
            @RequestBody Map<String, String> payload) {

        Long userId = Long.parseLong(payload.get("userId"));
        String commentText = payload.get("commentText");

        ActivityDTO dto = activityService.addComment(id, userId, commentText);
        return ResponseEntity.ok(dto);
    }
    @GetMapping("/points/history/{userId}")
    public ResponseEntity<List<Map<String, Object>>> getPointsHistory(@PathVariable Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<Map<String, Object>> history = new ArrayList<>();

        if (user.getPoints() != null) {
            for (UserPoints p : user.getPoints()) {
                Map<String, Object> map = new HashMap<>();
                map.put("date", p.getDate().toLocalDate().toString());
                map.put("points", p.getPoints());
                history.add(map);
            }
        }

        return ResponseEntity.ok(history);
    }
    @PostMapping("/{userId}/complete-activity")
    public ResponseEntity<Map<String, Object>> completeActivity(
            @PathVariable Long userId,
            @RequestBody Map<String, Object> payload) {

        Integer earnedPoints = Integer.parseInt(payload.get("earnedPoints").toString());
        Map<String, Object> response = activityService.completeActivity(userId, earnedPoints);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{userId}/recommended")
    public List<String> getUserRecommendedActivities(@PathVariable Long userId) {
        return activityService.getRecommendedActivities(userId);
    }
    @Transactional
    @PostMapping("/{userId}/recommended/complete")
    public ResponseEntity<Void> completeRecommendedActivity(
            @PathVariable Long userId,
            @RequestBody Map<String, Object> payload) {

        try {
            Long activityId = Long.valueOf((Integer) payload.get("activityId"));

            User user = userRepository.findById(userId).orElseThrow();
            SystemRecommendation recommendation = recommendationRepository.findById(activityId).orElseThrow();

            // --- Креирање на UserActivity ---
            UserActivity userActivity = new UserActivity();
            userActivity.setUser(user);
            userActivity.setActivity(recommendation);
            userActivity.setDone(true);
            userActivity.setCompletedAt(LocalDateTime.now());
            userActivity.setSuggestedPoints(recommendation.getSuggestedPoints());
            userActivityRepository.save(userActivity);

            // --- Додавање на поени во UserPoints листата ---
            UserPoints userPoint = new UserPoints();
            userPoint.setUser(user);
            userPoint.setActivity(null); // ова е препорачаната активност
            userPoint.setPoints(recommendation.getSuggestedPoints());
            userPoint.setDate(LocalDateTime.now()); // наместо setCreatedAt
            userPoint.setChallenge(null); // ако не е challenge

            if (user.getPoints() == null) {
                user.setPoints(new ArrayList<>());
            }
            user.getPoints().add(userPoint);

            userRepository.save(user);

            return ResponseEntity.ok().build();

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }



}
