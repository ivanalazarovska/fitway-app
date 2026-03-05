package com.example.backend.service.impl;

import com.example.backend.models.Badge;
import com.example.backend.models.User;
import com.example.backend.models.UserBadge;
import com.example.backend.models.UserPoints;
import com.example.backend.models.dto.UserDTO;
import com.example.backend.models.dto.UserLeaderboardDTO;
import com.example.backend.models.dto.UserProfileDTO;
import com.example.backend.repository.*;
import com.example.backend.service.UserService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    private final RecipeRepository recipeRepository;

    private final ActivityRepository activityRepository;


    private final BadgeRepository badgeRepository;

    private final UserBadgeRepository userBadgeRepository;

    private final UserPointsRepository userPointsRepository;

    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository,PasswordEncoder passwordEncoder, RecipeRepository recipeRepository, ActivityRepository activityRepository,BadgeRepository badgeRepository,UserBadgeRepository userBadgeRepository,UserPointsRepository userPointsRepository) {
        this.userRepository = userRepository;
        this.recipeRepository = recipeRepository;
        this.activityRepository = activityRepository;
        this.badgeRepository = badgeRepository;
        this.userBadgeRepository = userBadgeRepository;
        this.userPointsRepository=userPointsRepository;
        this.passwordEncoder=passwordEncoder;
    }


    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @Override
    public User findById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @Override
    public User findByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @Override
    public UserDTO convertToDto(User user) {
        UserDTO dto = new UserDTO();
        dto.setId(user.getId());
        dto.setUsername(user.getUsername());
        dto.setName(user.getName());
        dto.setSurname(user.getSurname());
        dto.setEmail(user.getEmail());
        dto.setRole(user.getRole());
        dto.setStatus(user.getStatus());
        dto.setGoal(user.getGoal());
        return dto;
    }


    @Override
    public User createUser(User user) {
        return userRepository.save(user);
    }
    public User updateUser(Long id, User updatedUser) {
        // Пронаоѓање на корисникот, враќа null ако не постои
        User existingUser = userRepository.findById(id).orElse(null);
        if (existingUser == null) return null;

        if (updatedUser.getUsername() != null && !updatedUser.getUsername().isEmpty()) {
            existingUser.setUsername(updatedUser.getUsername());
        }

        if (updatedUser.getEmail() != null && !updatedUser.getEmail().isEmpty()) {
            existingUser.setEmail(updatedUser.getEmail());
        }

        if (updatedUser.getPassword() != null && !updatedUser.getPassword().isEmpty()) {
            existingUser.setPassword(passwordEncoder.encode(updatedUser.getPassword()));
        }

        return userRepository.save(existingUser);
    }

    @Override
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
    public UserProfileDTO getUserProfile(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        UserProfileDTO dto = new UserProfileDTO();
        dto.setId(user.getId());
        dto.setFullName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setProfileImage(user.getProfileImage());

        // ✅ Додади ја оваа линија ако имаш поле goal во User и во DTO
        dto.setGoal(user.getGoal());

        int totalPoints = user.getPoints() == null
                ? 0
                : user.getPoints().stream().mapToInt(UserPoints::getPoints).sum();
        dto.setTotalPoints(totalPoints);

        dto.setTotalRecipes(recipeRepository.countByUser_Id(userId));

        dto.setTotalLikesReceived(recipeRepository.getTotalLikesForUser(userId));

        List<String> activities = activityRepository.findTop5ByUserIdOrderByDateDesc(userId)
                .stream().map(a -> a.getName()).collect(Collectors.toList());
        dto.setRecentActivities(activities);

        return dto;
    }

    public String storeProfilePicture(Long userId, MultipartFile file) throws IOException {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // За пример: зачувај сликата локално или на cloud storage
        String filename = "profile_" + userId + "_" + file.getOriginalFilename();
        Path uploadPath = Paths.get("uploads/" + filename);
        Files.createDirectories(uploadPath.getParent());
        Files.write(uploadPath, file.getBytes());

        // зачувај URL во база
        user.setProfileImage("/uploads/" + filename);
        userRepository.save(user);

        return user.getProfileImage();
    }
    @Override
    public User updateUserGoal(Long userId, String goal) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setGoal(goal);
        return userRepository.save(user);
    }
    public Map<String, Object> getGoalProgress(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        int totalPoints = user.getPoints() == null
                ? 0
                : user.getPoints().stream().mapToInt(UserPoints::getPoints).sum();

        int goalPoints = user.getGoalPoints() != null ? user.getGoalPoints() : 1000; // default goal

        double progress = Math.min((totalPoints * 100.0) / goalPoints, 100.0);

        String message;
        if (progress < 25) {
            message = "Every beginning is tough! Keep taking small steps toward your goal 💪";
        } else if (progress < 50) {
            message = "Great start! You’re already halfway there 🚀";
        } else if (progress < 75) {
            message = "Amazing progress! You’re getting close to your goal 🔥";
        } else if (progress < 100) {
            message = "Almost there! Don’t give up, the finish line is in sight 🏁";
        } else {
            message = "Congratulations! You’ve achieved your goal 🎉";
        }

        return Map.of(
                "goal", user.getGoal(),
                "goalPoints", goalPoints,
                "totalPoints", totalPoints,
                "progress", progress,
                "message", message
        );
    }
    @Transactional
    public List<Badge> awardBadgesForUser(User user) {
        int totalPoints = userPointsRepository.findByUser(user)
                .stream()
                .mapToInt(UserPoints::getPoints)
                .sum();

        // 1️⃣ Земаме badges кои корисникот ги нема
        Set<Long> existingBadgeIds = userBadgeRepository.findByUserId(user.getId())
                .stream()
                .map(ub -> ub.getBadge().getId())
                .collect(Collectors.toSet());

        List<Badge> allBadges = badgeRepository.findAll();

        List<UserBadge> newUserBadges = new ArrayList<>();
        List<Badge> newlyEarned = new ArrayList<>();

        for (Badge badge : allBadges) {
            if (totalPoints >= badge.getPointsThreshold() && !existingBadgeIds.contains(badge.getId())) {
                UserBadge ub = new UserBadge();
                ub.setUser(user);
                ub.setBadge(badge);
                ub.setEarnedAt(LocalDateTime.now());
                newUserBadges.add(ub);
                newlyEarned.add(badge);
            }
        }

        // 2️⃣ Save all нови badges
        if (!newUserBadges.isEmpty()) {
            userBadgeRepository.saveAll(newUserBadges);
        }

        return newlyEarned;
    }

    public List<Badge> getUserBadges(Long userId) {
        return userBadgeRepository.findByUserId(userId)
                .stream()
                .map(UserBadge::getBadge)
                .distinct()
                .toList();
    }

    public List<UserLeaderboardDTO> getWeeklyLeaderboard() {
        LocalDate today = LocalDate.now();
        LocalDate weekStart = today.with(DayOfWeek.MONDAY);
        LocalDate weekEnd = today.with(DayOfWeek.SUNDAY);

        List<Object[]> results = userPointsRepository.findWeeklyPoints(
                weekStart.atStartOfDay(),
                weekEnd.atTime(23, 59, 59)
        );

        return results.stream()
                .map(r -> new UserLeaderboardDTO((String) r[0], ((Number) r[1]).intValue()))
                .collect(Collectors.toList());
    }

}