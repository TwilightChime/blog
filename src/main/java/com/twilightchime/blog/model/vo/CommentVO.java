package com.twilightchime.blog.model.vo;

import com.twilightchime.blog.model.dto.Comment.CommentBaseDTO;
import com.twilightchime.blog.model.dto.blog.BlogBaseDTO;
import com.twilightchime.blog.model.dto.user.UserBaseDTO;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CommentVO {
    private Long id;
    private String content;
    private String username;
    private String avatar;
    private String email;
    private LocalDateTime createTime;
    private CommentBaseDTO parentComment;
    private BlogBaseDTO blog;
    private UserBaseDTO user;
}
