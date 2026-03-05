package com.example.backend.webcontroller;

import com.example.backend.models.Badge;
import com.example.backend.models.Post;
import com.example.backend.models.User;
import com.example.backend.models.UserBadge;
import com.example.backend.models.dto.UserDTO;
import com.example.backend.models.dto.UserLeaderboardDTO;
import com.example.backend.models.dto.UserProfileDTO;
import com.example.backend.repository.RecipeRepository;
import com.example.backend.repository.UserRepository;
import com.example.backend.service.PostService;
import com.example.backend.service.RecipeService;
import com.example.backend.service.UserService;
import com.example.backend.service.impl.UserServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.xml.stream.events.Comment;
import java.security.Principal;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/users")
@CrossOrigin(origins="http://localhost:3000", allowCredentials = "true")
public class UserController {

    private final UserService userService;

    private final RecipeRepository recipeRepository;

    private final RecipeService recipeService;

    private final PostService postService;

    private final UserRepository userRepository;



    public UserController(UserService userService,PostService postService, RecipeService recipeService,RecipeRepository recipeRepository,UserRepository userRepository) {
        this.userService = userService;
        this.recipeRepository = recipeRepository;
        this.recipeService=recipeService;
        this.userRepository=userRepository;
        this.postService=postService;
    }




    @GetMapping
    public ResponseEntity<List<UserDTO>> getAllUsers() {
        List<User> users = userService.getAllUsers();
        List<UserDTO> dtos = users.stream()
                .map(userService::convertToDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }


    @GetMapping("/{id}")
    public ResponseEntity<UserDTO> getUserById(@PathVariable Long id) {
        try {
            User user = userService.findById(id);
            UserDTO dto = userService.convertToDto(user);
            return ResponseEntity.ok(dto);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }


    @GetMapping("/by-username/{username}")
    public ResponseEntity<UserDTO> getUserByUsername(@PathVariable String username) {
        User user = userService.findByUsername(username);
        if (user == null) {
            return ResponseEntity.notFound().build();
        }
        UserDTO dto = userService.convertToDto(user);
        return ResponseEntity.ok(dto);
    }
    @GetMapping("/{id}/profile")
    public ResponseEntity<UserProfileDTO> getUserProfile(@PathVariable Long id) {
        try {
            UserProfileDTO dto = userService.getUserProfile(id);
            return ResponseEntity.ok(dto);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/{id}/uploadProfilePicture")
    public ResponseEntity<String> uploadProfilePicture(@PathVariable Long id,
                                                       @RequestParam("file") MultipartFile file) {
        try {
            String imageUrl = userService.storeProfilePicture(id, file);
            return ResponseEntity.ok(imageUrl);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }
    @GetMapping("/me")
    public ResponseEntity<?> getCurrentUser(HttpServletRequest request) {
        User user = (User) request.getSession().getAttribute("user");
        if (user == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("User not logged in");
        }

        UserDTO dto = new UserDTO();
        dto.setId(user.getId());
        dto.setUsername(user.getUsername());
        dto.setName(user.getName());
        dto.setSurname(user.getSurname());
        dto.setEmail(user.getEmail());
        dto.setRole(user.getRole());
        dto.setStatus(user.getStatus());
        dto.setProfileImage(user.getProfileImage());
        dto.setGoal(user.getGoal());

        return ResponseEntity.ok(dto);
    }

    @GetMapping("/users/{username}/total-likes")
    public Long getUserTotalLikes(@PathVariable String username) {
        return recipeService.getTotalLikesByUser(username);
    }
    @DeleteMapping("/posts/{postId}")
    public ResponseEntity<?> deletePost(@PathVariable Long postId, @AuthenticationPrincipal User currentUser) {
        try {
            postService.deletePost(postId, currentUser);
            return ResponseEntity.ok().build();
        } catch (RuntimeException ex) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(ex.getMessage());
        }
    }

    @DeleteMapping("/comments/{commentId}")
    public ResponseEntity<?> deleteComment(@PathVariable Long commentId, @AuthenticationPrincipal User currentUser) {
        try {
            postService.deleteComment(commentId, currentUser);
            return ResponseEntity.ok().build();
        } catch (RuntimeException ex) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(ex.getMessage());
        }
    }

    @PutMapping("/{userId}/goal")
    public ResponseEntity<User> updateGoal(@PathVariable Long userId, @RequestBody Map<String, String> body) {
        String goal = body.get("goal");
        User updatedUser = userService.updateUserGoal(userId, goal);
        return ResponseEntity.ok(updatedUser);
    }
    @GetMapping("/{userId}/progress")
    public ResponseEntity<Map<String, Object>> getUserGoalProgress(@PathVariable Long userId) {
        try {
            Map<String, Object> progressInfo = ((UserServiceImpl) userService).getGoalProgress(userId);
            return ResponseEntity.ok(progressInfo);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }
    @GetMapping("/{userId}/badges")
    public List<Badge> getUserBadges(@PathVariable Long userId) {
        return userService.getUserBadges(userId);
    }
    @GetMapping("/leaderboard/weekly")
    public List<UserLeaderboardDTO> getWeeklyLeaderboard() {
        return userService.getWeeklyLeaderboard();
    }
    // Update user by id
    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User updatedUser) {
        try {
            User user = userService.updateUser(id, updatedUser);
            return ResponseEntity.ok(user);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

}
