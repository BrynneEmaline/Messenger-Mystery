package com.aimgame.backend.service.impl;
import java.util.List;

import com.aimgame.backend.dto.ForumCommentDto;
import com.aimgame.backend.dto.ForumCommentRequestDto;
import com.aimgame.backend.dto.ForumDto;
import com.aimgame.backend.dto.ForumPostDto;
import com.aimgame.backend.dto.ForumPostRequestDto;
import com.aimgame.backend.service.ForumService;

public class ForumServiceImpl implements ForumService {
    
    
    List<ForumDto> getForums();

    ForumDto getForumById(Long forumId);

    List<ForumPostDto> getPosts(Long forumId);

    ForumPostDto getPostById(Long forumId, Long postId);

    List<ForumCommentDto> getComments(Long postId);

    ForumCommentDto getCommentById(Long commentId);

    ForumCommentDto makeComment(Long postId, ForumCommentRequestDto commentRequestDto);
 
    void deleteComment(Long commentId);

    void makePost(Long forumId, ForumPostRequestDto forumPostRequestDto);

    void deletePost(Long postId);
}
