package com.twilightchime.blog.convert.vo;

import com.twilightchime.blog.convert.TagBaseConvert;
import com.twilightchime.blog.convert.TypeBaseConvert;
import com.twilightchime.blog.convert.UserBaseConvert;
import com.twilightchime.blog.entity.Blog;
import com.twilightchime.blog.model.vo.BlogVO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = {TypeBaseConvert.class, TagBaseConvert.class, UserBaseConvert.class})
public interface BlogVoConvert {
    BlogVO toVo(Blog entity);
}
