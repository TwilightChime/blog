package com.twilightchime.blog.model.vo;

import com.twilightchime.blog.model.vo.dashboard.*;
import lombok.Data;

import java.util.List;

@Data
public class DashboardVO {
    private SummaryVO summary;
    private List<DatePointVO> trend;
    private List<TagDashboardVO> tags;
    private List<TypeDashboardVO> categories;
    private List<UserSourceVO> userSources;
    private List<BlogVO> latestBlogs;
    private List<CommentVO> latestComments;
}
