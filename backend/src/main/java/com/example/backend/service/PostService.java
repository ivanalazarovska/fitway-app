package com.example.backend.service;

import com.example.backend.models.ForumComment;
import com.example.backend.models.Post;
import com.example.backend.models.User;
import com.example.backend.models.dto.ForumCommentDTO;
import com.example.backend.models.dto.ForumPostDTO;

import java.util.List;

public interface PostService {

    ForumPostDTO createPost(Long userId, String title, String content);

    // Изменето за да се предаде тековниот корисник кој го гледа
    List<ForumPostDTO> getAllPosts(Long currentUserId);

    void deletePost(Long postId);

    ForumCommentDTO addComment(Long userId, Long postId, String content);

    List<ForumCommentDTO> getComments(Long postId);

    void deleteComment(Long commentId);

    String toggleLike(Long userId, Long postId);
    // --- Posts ---
    Post findPostById(Long postId);

    void deletePost(Long postId, User currentUser);

    // --- Comments ---
    ForumComment findCommentById(Long commentId);
    void deleteComment(Long commentId, User currentUser);
}
