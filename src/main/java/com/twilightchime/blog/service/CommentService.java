package com.twilightchime.blog.service;

import com.twilightchime.blog.model.vo.CommentVO;

import java.time.LocalDateTime;
import java.util.List;

public interface CommentService {
    List<CommentVO> findRecentComments(Long range);

    Long countByCreateTime(LocalDateTime start, LocalDateTime end);
}
