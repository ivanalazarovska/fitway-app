package com.example.backend.service.impl;

import com.example.backend.models.dto.ForumCommentDTO;
import com.example.backend.models.dto.ForumPostDTO;
import com.example.backend.models.ForumComment;
import com.example.backend.models.ForumPostLike;
import com.example.backend.models.Post;
import com.example.backend.models.User;
import com.example.backend.repository.ForumCommentRepository;
import com.example.backend.repository.ForumPostLikeRepository;
import com.example.backend.repository.PostRepository;
import com.example.backend.repository.UserRepository;
import com.example.backend.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PostServiceImpl implements PostService {

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ForumCommentRepository commentRepository;

    @Autowired
    private ForumPostLikeRepository likeRepository;

    // ----- POSTS -----

    public ForumPostDTO createPost(Long userId, String title, String content) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Post post = new Post();
        post.setTitle(title);
        post.setContent(content);
        post.setCreatedAt(LocalDateTime.now());
        post.setUser(user);

        Post savedPost = postRepository.save(post);
        return mapToDTO(savedPost, userId);
    }

    public List<ForumPostDTO> getAllPosts(Long currentUserId) {
        return postRepository.findAll()
                .stream()
                .map(post -> mapToDTO(post, currentUserId))
                .collect(Collectors.toList());
    }

    public void deletePost(Long postId) {
        postRepository.deleteById(postId);
    }



    public ForumCommentDTO addComment(Long userId, Long postId, String content) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("Post not found"));

        ForumComment comment = new ForumComment();
        comment.setUser(user);
        comment.setPost(post);
        comment.setContent(content);
        comment.setCreatedAt(LocalDateTime.now());

        ForumComment savedComment = commentRepository.save(comment);
        return mapToCommentDTO(savedComment);
    }

    public List<ForumCommentDTO> getComments(Long postId) {
        return commentRepository.findByPostId(postId)
                .stream()
                .map(this::mapToCommentDTO)
                .collect(Collectors.toList());
    }

    public void deleteComment(Long commentId) {
        commentRepository.deleteById(commentId);
    }



    public String toggleLike(Long userId, Long postId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("Post not found"));

        Optional<ForumPostLike> existingLike = likeRepository.findByUserAndPost(user, post);

        if (existingLike.isPresent()) {
            likeRepository.delete(existingLike.get());
            return "Unliked";
        } else {
            ForumPostLike like = new ForumPostLike();
            like.setUser(user);
            like.setPost(post);
            like.setLikedAt(LocalDateTime.now());
            likeRepository.save(like);
            return "Liked";
        }
    }



    private ForumPostDTO mapToDTO(Post post, Long currentUserId) {
        ForumPostDTO dto = new ForumPostDTO();
        dto.setId(post.getId());
        dto.setTitle(post.getTitle());
        dto.setContent(post.getContent());
        dto.setCreatedAt(post.getCreatedAt());
        dto.setUsername(post.getUser().getUsername());


        dto.setUserImage(post.getUser().getProfileImage());

        dto.setLikesCount(post.getLikes() != null ? post.getLikes().size() : 0);

        boolean likedByUser = post.getLikes() != null && post.getLikes().stream()
                .anyMatch(like -> like.getUser().getId().equals(currentUserId));
        dto.setLikedByCurrentUser(likedByUser);

        if (post.getComments() != null) {
            dto.setComments(post.getComments()
                    .stream()
                    .map(this::mapToCommentDTO)
                    .collect(Collectors.toList()));
        }

        return dto;
    }

    private ForumCommentDTO mapToCommentDTO(ForumComment comment) {
        ForumCommentDTO dto = new ForumCommentDTO();
        dto.setId(comment.getId());
        dto.setContent(comment.getContent());
        dto.setCreatedAt(comment.getCreatedAt());
        dto.setUsername(comment.getUser().getUsername());


        dto.setUserImage(comment.getUser().getProfileImage());

        return dto;
    }

    public Post findPostById(Long postId) {
        return postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("Post not found"));
    }

    public void deletePost(Long postId, User currentUser) {
        Post post = findPostById(postId);
        if (!post.getUser().getId().equals(currentUser.getId())) {
            throw new RuntimeException("You can only delete your own posts");
        }
        postRepository.delete(post);
    }


    public ForumComment findCommentById(Long commentId) {
        return commentRepository.findById(commentId)
                .orElseThrow(() -> new RuntimeException("Comment not found"));
    }

    public void deleteComment(Long commentId, User currentUser) {
        ForumComment comment = findCommentById(commentId);
        if (!comment.getUser().getId().equals(currentUser.getId())) {
            throw new RuntimeException("You can only delete your own comments");
        }
        commentRepository.delete(comment);
    }
}
