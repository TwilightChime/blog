package com.twilightchime.blog.service;

import com.twilightchime.blog.dao.BlogRepository;
import com.twilightchime.blog.enums.TimeGranularity;
import com.twilightchime.blog.exception.BusinessException;
import com.twilightchime.blog.model.vo.dashboard.TimeSeriesPoint;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.temporal.IsoFields;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class BlogStatisticsService {

    private final BlogRepository blogRepository;

    /**
     * 按维度统计日期区间内的博客数
     *
     * @param startDate   开始日期（含）
     * @param endDate     结束日期（含）
     * @param granularity 统计维度
     */
    public List<TimeSeriesPoint> statistics(LocalDate startDate,
                                            LocalDate endDate,
                                            TimeGranularity granularity) {
        if (startDate.isAfter(endDate)) {
            throw new BusinessException("开始日期不能晚于结束日期");
        }

        // 1. 构造查询范围（左闭右开，避免漏掉最后一秒）
        LocalDateTime start = startDate.atStartOfDay();
        LocalDateTime end = endDate.plusDays(1).atStartOfDay();

        // 2. 根据维度选择格式
        String format = switch (granularity) {
            case DAY -> "%Y-%m-%d";
            case WEEK -> "%x-W%v";   // ISO 周（周一为第一天）
            case MONTH -> "%Y-%m";
            case YEAR -> "%Y";
        };

        // 3. 查数据库，得到 (timeKey, count) 列表
        List<Object[]> rows = blogRepository.countGroupByFormat(start, end, format);

        // 4. 转为 Map，方便补零
        Map<String, Long> countMap = new HashMap<>();
        for (Object[] row : rows) {
            String key = (String) row[0];
            long cnt = ((Number) row[1]).longValue();  // 必须用 Number 转换
            countMap.put(key, cnt);
        }

        // 5. 按维度补零，生成完整时间序列
        return fillTimeSeries(startDate, endDate, granularity, countMap);
    }

    /**
     * 补零：从起点到终点逐个步进，缺失的补 0
     */
    private List<TimeSeriesPoint> fillTimeSeries(LocalDate startDate,
                                                 LocalDate endDate,
                                                 TimeGranularity granularity,
                                                 Map<String, Long> countMap) {
        List<TimeSeriesPoint> result = new ArrayList<>();

        switch (granularity) {
            case DAY -> {
                for (LocalDate d = startDate; !d.isAfter(endDate); d = d.plusDays(1)) {
                    String key = d.format(DateTimeFormatter.ISO_LOCAL_DATE);
                    result.add(new TimeSeriesPoint(key, countMap.getOrDefault(key, 0L)));
                }
            }
            case WEEK -> {
                // 对齐到起点所在的周一
                LocalDate cursor = startDate.with(DayOfWeek.MONDAY);
                for (; !cursor.isAfter(endDate); cursor = cursor.plusWeeks(1)) {
                    String key = formatIsoWeek(cursor);
                    result.add(new TimeSeriesPoint(key, countMap.getOrDefault(key, 0L)));
                }
            }
            case MONTH -> {
                YearMonth startYm = YearMonth.from(startDate);
                YearMonth endYm = YearMonth.from(endDate);
                for (YearMonth ym = startYm; !ym.isAfter(endYm); ym = ym.plusMonths(1)) {
                    String key = ym.format(DateTimeFormatter.ofPattern("yyyy-MM"));
                    result.add(new TimeSeriesPoint(key, countMap.getOrDefault(key, 0L)));
                }
            }
            case YEAR -> {
                int startYear = startDate.getYear();
                int endYear = endDate.getYear();
                for (int y = startYear; y <= endYear; y++) {
                    String key = String.valueOf(y);
                    result.add(new TimeSeriesPoint(key, countMap.getOrDefault(key, 0L)));
                }
            }
        }
        return result;
    }

    /**
     * 生成与 MySQL '%x-W%v' 格式一致的 ISO 周标签
     * 如 2025-01-06（周一）→ "2025-W02"
     */
    private String formatIsoWeek(LocalDate date) {
        int weekYear = date.get(IsoFields.WEEK_BASED_YEAR);
        int week = date.get(IsoFields.WEEK_OF_WEEK_BASED_YEAR);
        return String.format("%d-W%02d", weekYear, week);
    }
}