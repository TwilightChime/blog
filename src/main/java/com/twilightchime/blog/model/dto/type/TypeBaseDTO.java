package com.twilightchime.blog.model.dto.type;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class TypeBaseDTO {
    private Long id;
    private String name;
    private String picUrl;
    private String color;
}
