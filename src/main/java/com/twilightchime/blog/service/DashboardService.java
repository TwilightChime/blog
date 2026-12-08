package com.twilightchime.blog.service;

import com.twilightchime.blog.model.vo.DashboardVO;
import com.twilightchime.blog.model.vo.dashboard.DatePointVO;
import com.twilightchime.blog.model.vo.dashboard.SummaryVO;
import com.twilightchime.blog.model.vo.dashboard.UserSourceVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DashboardService {
    private final UserService userService;
    private final TagService tagService;
    private final TypeService typeService;
    private final BlogService blogService;
    private final CommentService commentService;

    @Transactional(readOnly = true)
    public DashboardVO findDashboard(Long range) {
        DashboardVO dashboardVO = new DashboardVO();
        dashboardVO.setCategories(typeService.findHotType(10));
        dashboardVO.setTags(tagService.findHotTags(10));
        dashboardVO.setLatestBlogs(blogService.findRecentBlogs(range));
        dashboardVO.setLatestComments(commentService.findRecentComments(range));

        SummaryVO summary = new SummaryVO(100L, 200L, 300L, 400L, SummaryVO.builder().views(20L).articles(20L).likes(20L).comments(20L).build());
        dashboardVO.setSummary(summary);

        List<DatePointVO> trend = new java.util.ArrayList<>(Collections.singletonList(DatePointVO.builder().date(LocalDateTime.parse("2020-12-14T12:00:50")).views(90L).articles(80L).likes(70L).comments(60L).build()));
        trend.add(DatePointVO.builder().date(LocalDateTime.parse("2023-12-14T12:00:50")).views(60L).articles(70L).likes(80L).comments(90L).build());
        trend.add(DatePointVO.builder().date(LocalDateTime.parse("2026-10-14T12:00:50")).views(40L).articles(90L).likes(60L).comments(70L).build());
        dashboardVO.setTrend(trend);
        
        List<UserSourceVO> userSources = new ArrayList<>();
//        userSources.add(UserSourceVO.builder().city("beijing").count(4L).latitude(39.9).longitude(116.41).build());
//        userSources.add(UserSourceVO.builder().city("xianghai").count(5L).latitude(31.2).longitude(121.5).build());
//        userSources.add(UserSourceVO.builder().city("shengzhen").count(2L).latitude(22.5).longitude(114).build());
        dashboardVO.setUserSources(userSources);

        return dashboardVO;
    }

}
