package com.example.schedule.dto;

import lombok.*;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WorkScheduleResponse {
    private Long id;
    private String employeeName;
    private String shiftName;
    private String timeRange;
    private LocalDate workingDate;
}
