package com.twilightchime.blog.model.vo.dashboard;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TypeDashboardVO {
    private Long id;
    private String name;
    private String color;

    @Column(name = "pic_url")
    private  String picUrl;
    private Long count;
}
