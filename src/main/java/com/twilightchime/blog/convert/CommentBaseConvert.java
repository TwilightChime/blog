package com.twilightchime.blog.convert;

import com.twilightchime.blog.entity.Comment;
import com.twilightchime.blog.model.dto.Comment.CommentBaseDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CommentBaseConvert {
    CommentBaseDTO toBaseDto(Comment entity);
}
