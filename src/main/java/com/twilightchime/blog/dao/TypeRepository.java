package com.twilightchime.blog.dao;

import com.twilightchime.blog.entity.Type;
import com.twilightchime.blog.model.vo.dashboard.TypeDashboardVO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TypeRepository extends JpaRepository<Type, Long> {
    @Query("Select t From Type t Where (:name is null or :name = '' or t.name Like %:name%)")
    Page<Type> findPageByNameLike(String name, Pageable pageable);

    @Query(value = "Select t.id, t.name, t.color, t.pic_url, count(b.id) as count from t_type t " +
            "left join t_blog b on t.id = b.type_id group by t.id, t.name " +
            "order by count desc limit :limit", nativeQuery = true)
    List<TypeDashboardVO> findHotTypes(int limit);

    boolean existsByName(String name);
}
