package com.twilightchime.blog.model.vo.dashboard;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TimeSeriesPoint {
    private String timeKey;  // "2025-01-15", "2025-W03", "2025-01", "2025"
    private Long count;
}