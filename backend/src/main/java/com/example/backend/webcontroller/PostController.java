package com.example.backend.webcontroller;

import com.example.backend.models.User;
import com.example.backend.models.dto.ForumCommentDTO;
import com.example.backend.models.dto.ForumPostDTO;
import com.example.backend.repository.UserRepository;
import com.example.backend.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/forum")
@CrossOrigin(origins = "http://localhost:3000", allowCredentials = "true")
public class PostController {

    @Autowired
    private PostService postService;

    @Autowired
    private UserRepository userRepository;
    // ----- POSTS -----

    @PostMapping("/create")
    public ForumPostDTO createPost(@RequestParam Long userId,
                                   @RequestParam String title,
                                   @RequestParam String content) {
        return postService.createPost(userId, title, content);
    }

    @GetMapping
    public List<ForumPostDTO> getAllPosts(@RequestParam Long currentUserId) {
        return postService.getAllPosts(currentUserId);
    }


    // ----- COMMENTS -----

    @PostMapping("/{postId}/comment")
    public ForumCommentDTO addComment(@PathVariable Long postId,
                                      @RequestParam Long userId,
                                      @RequestParam String content) {
        return postService.addComment(userId, postId, content);
    }

    @GetMapping("/{postId}/comments")
    public List<ForumCommentDTO> getComments(@PathVariable Long postId) {
        return postService.getComments(postId);
    }


    // ----- LIKES -----

    @PostMapping("/{postId}/like")
    public String toggleLike(@PathVariable Long postId,
                             @RequestParam Long userId) {
        return postService.toggleLike(userId, postId);
    }
    @DeleteMapping("/posts/{postId}")
    public ResponseEntity<?> deletePost(@PathVariable Long postId, @RequestParam Long currentUserId) {
        try {
            User currentUser = userRepository.findById(currentUserId)
                    .orElseThrow(() -> new RuntimeException("User not found"));
            postService.deletePost(postId, currentUser);
            return ResponseEntity.ok().build();
        } catch (RuntimeException ex) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(ex.getMessage());
        }
    }

    @DeleteMapping("/comments/{commentId}")
    public ResponseEntity<?> deleteComment(@PathVariable Long commentId, @RequestParam Long currentUserId) {
        try {
            User currentUser = userRepository.findById(currentUserId)
                    .orElseThrow(() -> new RuntimeException("User not found"));
            postService.deleteComment(commentId, currentUser);
            return ResponseEntity.ok().build();
        } catch (RuntimeException ex) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(ex.getMessage());
        }
    }

}
