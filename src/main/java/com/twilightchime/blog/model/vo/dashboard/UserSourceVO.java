package com.twilightchime.blog.model.vo.dashboard;

import com.twilightchime.blog.model.dto.user.UserBaseDTO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
public class UserSourceVO {
    private String province;
    private Long count;
    private List<UserBaseDTO> users;
}
