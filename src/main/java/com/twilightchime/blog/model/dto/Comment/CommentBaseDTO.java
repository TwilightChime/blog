package com.twilightchime.blog.model.dto.Comment;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CommentBaseDTO {
    private Long id;
    private String content;
    private String username;
    private String avatar;
    private String email;
    private LocalDateTime createTime;
}
