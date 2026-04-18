package com.examly.springapp.repository;

import com.examly.springapp.model.CommunityPost;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CommunityPostRepository extends JpaRepository<CommunityPost, Long> {
    List<CommunityPost> findByUserId(Long userId);
    List<CommunityPost> findByPlantId(Long plantId);
}
