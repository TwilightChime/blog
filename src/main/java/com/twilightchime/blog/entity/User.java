package com.twilightchime.blog.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "t_user")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = {"blogs"})
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "default_seq")
    @SequenceGenerator(name = "default_seq",
            sequenceName = "hibernate_sequence",
            allocationSize = 1)
    private Long id;
    private String nickname;
    private String username;
    private String password;
    private String email;
    private String avatar;

    @Column(name = "login_province")
    private String loginProvince;

    @Column(name = "login_city")
    private String loginCity;

    @Column(name = "login_lat")
    private String loginLat;

    @Column(name = "login_lng")
    private String loginLng;
    private String type;

    @CreatedDate
    @Column(name = "create_time", insertable = false, updatable = false)
    private LocalDateTime createTime;

    @LastModifiedDate
    @Column(name = "create_time", insertable = false, updatable = false)
    private LocalDateTime updateTime;

    @CreatedDate
    private LocalDateTime lastLoginTime;

    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY)
    @JsonIgnoreProperties("user")
    private List<Blog> blogs;
}
