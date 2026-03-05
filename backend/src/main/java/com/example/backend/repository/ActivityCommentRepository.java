package com.example.backend.repository;

import com.example.backend.models.ActivityComment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ActivityCommentRepository extends JpaRepository<ActivityComment, Long> {}
