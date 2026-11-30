package com.twilightchime.blog.model.vo.dashboard;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
public class DatePointVO {
    private LocalDateTime date;
    private Long views;
    private Long articles;
    private Long likes;
    private Long comments;
}
