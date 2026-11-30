package com.twilightchime.blog.convert.vo;

import com.twilightchime.blog.convert.BlogBaseConvert;
import com.twilightchime.blog.convert.CommentBaseConvert;
import com.twilightchime.blog.convert.UserBaseConvert;
import com.twilightchime.blog.entity.Comment;
import com.twilightchime.blog.model.vo.CommentVO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = {CommentBaseConvert.class, BlogBaseConvert.class, UserBaseConvert.class})
public interface CommentVoConvert {
    CommentVO toVo(Comment entity);
}
