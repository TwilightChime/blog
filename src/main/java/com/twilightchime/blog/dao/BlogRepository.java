package com.twilightchime.blog.dao;

import com.twilightchime.blog.entity.Blog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface BlogRepository extends JpaRepository<Blog, Long>, JpaSpecificationExecutor<Blog> {
    @Query(value = "select b.* from t_blog b where b.create_time >= :start and b.create_time <= :end order by b.create_time desc limit :limit", nativeQuery = true)
    List<Blog> findRecentBlogs(LocalDateTime start, LocalDateTime end, int limit);

    @Query("select count(b) from Blog b where b.createTime >= :start and b.createTime <= :end")
    Long countByCreateTime(LocalDateTime start, LocalDateTime end);

    @Query("select sum(b.views) from Blog b where b.createTime >= :start and b.createTime <= :end")
    Long countViewsByCreateTime(LocalDateTime start, LocalDateTime end);

    @Query("select sum(b.appreciation) from Blog b where b.createTime >= :start and b.createTime <= :end")
    Long countAppreciationByCreateTime(LocalDateTime start, LocalDateTime end);

    //============================================
    @Query("select sum(b.views) from Blog b")
    Long countViews();

    @Query("select sum(b.appreciation) from Blog b")
    Long countAppreciate();

    @Query("select count (c) from Comment c")
    Long countComment();

    @Query("select function('date_format',b.createTime, '%Y-%m') AS MONTH,sum(b.views) as views from Blog b group by MONTH order by MONTH desc")
    List<String> ViewCountByMonth();

    @Query("select function('date_format',b.createTime, '%Y-%m') AS MONTH, count (b) as blogs from Blog b group by MONTH order by MONTH desc")
    List<String> BlogCountByMonth();

    @Query("select function('date_format',b.createTime, '%Y-%m') AS MONTH,sum(b.appreciation) as appreciate from Blog b group by MONTH order by MONTH desc")
    List<String> appreciateCountByMonth();

    @Query(value = """
    SELECT DATE_FORMAT(create_time, :format) AS timeKey, COUNT(*) AS count
    FROM t_blog
    WHERE create_time >= :start AND create_time < :end
    GROUP BY timeKey
    ORDER BY timeKey
    """, nativeQuery = true)
    List<Object[]> countGroupByFormat(LocalDateTime start, LocalDateTime end, String format);
}
