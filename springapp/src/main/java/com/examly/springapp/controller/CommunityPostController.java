package com.examly.springapp.controller;

import com.examly.springapp.model.CommunityPost;
import com.examly.springapp.service.CommunityPostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/community-posts")
public class CommunityPostController {

    @Autowired
    private CommunityPostService communityPostService;

    @PostMapping
    public CommunityPost addPost(@RequestBody CommunityPost post) {
        return communityPostService.addPost(post);
    }

    @GetMapping
    public List<CommunityPost> getAllPosts() {
        return communityPostService.getAllPosts();
    }

    @GetMapping("/{id}")
    public Optional<CommunityPost> getPostById(@PathVariable Long id) {
        return communityPostService.getPostById(id);
    }

    @GetMapping("/user/{userId}")
    public List<CommunityPost> getByUser(@PathVariable Long userId) {
        return communityPostService.getByUser(userId);
    }

    @GetMapping("/plant/{plantId}")
    public List<CommunityPost> getByPlant(@PathVariable Long plantId) {
        return communityPostService.getByPlant(plantId);
    }

    @DeleteMapping("/{id}")
    public void deletePost(@PathVariable Long id) {
        communityPostService.deletePost(id);
    }
}
