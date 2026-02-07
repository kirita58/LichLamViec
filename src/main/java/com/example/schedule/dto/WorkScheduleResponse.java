package com.example.schedule.dto;

import lombok.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WorkScheduleResponse {
    private Integer id;
    private String employeeName;
    private String shiftName;
    private LocalTime startTime;
    private LocalTime endTime;
    private LocalDate workingDate;
    private String note;
    private Boolean status;
}
