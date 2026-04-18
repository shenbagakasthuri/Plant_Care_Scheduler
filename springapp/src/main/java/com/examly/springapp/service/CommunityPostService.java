package com.examly.springapp.service;

import com.examly.springapp.model.CommunityPost;
import com.examly.springapp.repository.CommunityPostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CommunityPostService {

    @Autowired
    private CommunityPostRepository communityPostRepository;

    public CommunityPost addPost(CommunityPost post) {
        return communityPostRepository.save(post);
    }

    public List<CommunityPost> getAllPosts() {
        return communityPostRepository.findAll();
    }

    public Optional<CommunityPost> getPostById(Long id) {
        return communityPostRepository.findById(id);
    }

    public List<CommunityPost> getByUser(Long userId) {
        return communityPostRepository.findByUserId(userId);
    }

    public List<CommunityPost> getByPlant(Long plantId) {
        return communityPostRepository.findByPlantId(plantId);
    }

    public void deletePost(Long id) {
        communityPostRepository.deleteById(id);
    }
}
