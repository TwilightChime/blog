package com.twilightchime.blog.service;

import com.twilightchime.blog.convert.vo.CommentVoConvert;
import com.twilightchime.blog.dao.CommentRepository;
import com.twilightchime.blog.entity.Comment;
import com.twilightchime.blog.model.vo.CommentVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements CommentService {
    private final CommentRepository commentRepository;
    private final CommentVoConvert commentVoConvert;

    @Override
    @Transactional(readOnly = true)
    public List<CommentVO> findRecentComments(Long range) {
//        List<Comment> comments = commentRepository.findRecentComments(LocalDateTime.now().minusDays(range), LocalDateTime.now(), 10);
        List<Comment> comments = commentRepository.findRecentComments(LocalDateTime.now().minusYears(range), LocalDateTime.now(), 10);
        return comments.stream().map(commentVoConvert::toVo).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Long countByCreateTime(LocalDateTime start, LocalDateTime end) {
        return commentRepository.countCommentByCreateTime(start, end);
    }
}
