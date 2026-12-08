package com.twilightchime.blog.dao;

import com.twilightchime.blog.entity.User;
import com.twilightchime.blog.model.dto.user.UserBaseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);

    @Query("select u from User u where (:username is null or :username = '' or u.username like %:username%)")
    Page<User> findPageByNameLike(String username, Pageable pageable);

    boolean existsByUsername(String username);

    @Query("select u.loginProvince, count(u) from User u group by u.loginProvince")
    List<Object> countGroupByProvince();

    @Query(value = "select new com.twilightchime.blog.model.dto.user.UserBaseDTO" +
            "(u.id, u.nickname, u.username, u.email, u.avatar, " +
            "u.loginProvince, u.loginCity, u.loginLat, u.loginLng, " +
            "u.type, u.createTime, u.updateTime, u.lastLoginTime) " +
            "from User u where u.loginProvince = :province order by u.createTime desc")
    List<UserBaseDTO> findListByLoginProvince(String province, Pageable pageable);
}
