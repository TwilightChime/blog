package com.twilightchime.blog.model.vo.dashboard;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class SummaryVO {
    private Long views;
    private Long articles;
    private Long likes;
    private Long comments;

    private SummaryVO changes;
}
