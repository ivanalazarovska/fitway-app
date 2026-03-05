package com.example.backend.repository;


import com.example.backend.models.Post;
import com.example.backend.models.ForumPostLike;
import com.example.backend.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ForumPostLikeRepository extends JpaRepository<ForumPostLike, Long> {
    Optional<ForumPostLike> findByUserAndPost(User user, Post post);
    Long countByPost(Post post);
}

