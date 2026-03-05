package com.example.backend.service;

import com.example.backend.models.Badge;
import com.example.backend.models.User;
import com.example.backend.models.UserBadge;
import com.example.backend.models.dto.UserDTO;
import com.example.backend.models.dto.UserLeaderboardDTO;
import com.example.backend.models.dto.UserProfileDTO;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;

public interface UserService {
    List<User> getAllUsers();
    User getUserById(Long id);
    User findById(Long id);
    User findByUsername(String username);
    UserDTO convertToDto(User user);
    User createUser(User user);
    User updateUser(Long id, User user);
    void deleteUser(Long id);
    UserProfileDTO getUserProfile(Long userId);
    String storeProfilePicture(Long userId, MultipartFile file)throws IOException;
    User updateUserGoal(Long userId, String goal);
    Map<String, Object> getGoalProgress(Long userId);
    List<Badge> getUserBadges(Long userId);
    List<UserLeaderboardDTO> getWeeklyLeaderboard();
    public List<Badge> awardBadgesForUser(User user);


}
