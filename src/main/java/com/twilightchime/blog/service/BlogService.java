package com.twilightchime.blog.service;

import com.twilightchime.blog.model.common.PageResult;
import com.twilightchime.blog.model.dto.blog.request.BlogCreateRequest;
import com.twilightchime.blog.model.dto.blog.request.BlogPageRequest;
import com.twilightchime.blog.model.dto.blog.request.BlogUpdateRequest;
import com.twilightchime.blog.model.vo.BlogDetailVO;
import com.twilightchime.blog.model.vo.BlogVO;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

public interface BlogService {

//    PageResult<BlogDetailVO> getBlogByPage(PageRequest pageRequest);

    PageResult<BlogVO> getBlogByPage(BlogPageRequest blogPageRequest);

    BlogDetailVO getBlogDetail(Long id);

    BlogDetailVO createBlog(BlogCreateRequest blogCreateRequest, Long typeId, Set<String> tagNames, Long userId);

    BlogDetailVO updateBlog(BlogUpdateRequest blogUpdateRequest, Long typeId, Set<String> tagNames);

    void deleteBlog(Long id);

    List<BlogVO> findRecentBlogs(Long range);

    Long countByCreateTime(LocalDateTime start, LocalDateTime end);

    Long countViewsByUpdateTime(LocalDateTime start, LocalDateTime end);

    Long countAppreciationsByUpdateTime(LocalDateTime start, LocalDateTime end);

    Long countBlog();

    Long countViews();

    Long countAppreciate();

    Long countComment();

    List<String> ViewCountByMonth();

    List<String> BlogCountByMonth();

    List<String> appreciateCountByMonth();
}
