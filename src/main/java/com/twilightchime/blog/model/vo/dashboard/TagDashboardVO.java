package com.twilightchime.blog.model.vo.dashboard;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TagDashboardVO {
    private Long id;
    private String name;
    private Long count;
}
