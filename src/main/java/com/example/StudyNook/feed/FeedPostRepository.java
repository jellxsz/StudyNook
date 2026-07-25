package com.example.StudyNook.feed;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface FeedPostRepository extends JpaRepository<FeedPost, UUID> {
    @Query("SELECT fp FROM FeedPost fp WHERE fp.user.id = :userId OR fp.user.id IN :friendIds " +
    "ORDER BY fp.createdAt DESC")
    List<FeedPost> findFeedForUser(@Param("userId") UUID userId, @Param("friendIds") List<UUID> friendIds);
}
