package com.twilightchime.blog.model.vo.dashboard;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class UserSourceVO {
    private String city;
    private Long count;
    private double latitude;
    private double longitude;
}
