package com.aimgame.backend.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.aimgame.backend.service.ForumService;
import com.aimgame.backend.dto.ForumPostDto;
import com.aimgame.backend.dto.ForumPostRequestDto;
import com.aimgame.backend.dto.ForumCommentDto;
import com.aimgame.backend.dto.ForumDto;
import com.aimgame.backend.dto.ForumCommentRequestDto;

@RestController
@RequestMapping("/forum")
@RequiredArgsConstructor
public class ForumController {

    private final ForumService forumService;

    @GetMapping("/forums")
    public List<ForumDto> getForums() {
        return forumService.getForums();
    }

    @GetMapping("/{forumId}")
    public ForumDto getForumById(@PathVariable Long forumId) {
        return forumService.getForumById(forumId);
    }

    @GetMapping("/{forumId}/posts")
    public List<ForumPostDto> getPosts(@PathVariable Long forumId) {
        return forumService.getPosts(forumId);
    }

    @GetMapping("/{forumId}/posts/{postId}")
    public ForumPostDto getPostById(@PathVariable Long forumId, @PathVariable Long postId) {
        return forumService.getPostById(forumId, postId);
    }

    @GetMapping("/posts/{postId}/comments")
    public List<ForumCommentDto> getComments(@PathVariable Long postId) {
        return forumService.getComments(postId);
    }

    @GetMapping("/comments/{commentId}")
    public ForumCommentDto getCommentById(@PathVariable Long commentId) {
        return forumService.getCommentById(commentId);
    }

    @PostMapping("/posts/{postId}/comments")
    public void makeComment(@PathVariable Long postId, @RequestBody ForumCommentRequestDto forumCommentRequestDto) {
        forumService.makeComment(postId, forumCommentRequestDto);
    }

    @DeleteMapping("/comments/{commentId}")
    public void deleteComment(@PathVariable Long commentId) {
        forumService.deleteComment(commentId);
    }

    @PostMapping("/forums/{forumId}/posts")
    public void makePost(@PathVariable Long forumId, @RequestBody ForumPostRequestDto forumPostRequestDto) {
        forumService.makePost(forumId, forumPostRequestDto);
    }

    @DeleteMapping("/posts/{postId}")
    public void deletePost(@PathVariable Long postId) {
        forumService.deletePost(postId);
    }

}
