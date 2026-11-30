package com.twilightchime.blog.dao;

import com.twilightchime.blog.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Long> {
    @Query(value = "select c.* from t_comment c where c.create_time >= :start and c.create_time <= :end order by c.create_time desc limit :limit", nativeQuery = true)
    List<Comment> findRecentComments(LocalDateTime start, LocalDateTime end, int limit);

    @Query("select count(c) from Comment c where c.createTime >= :start and c.createTime <= :end")
    Long countCommentByCreateTime(LocalDateTime start, LocalDateTime end);
}
