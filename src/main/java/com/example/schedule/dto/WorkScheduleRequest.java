package com.example.schedule.dto;

import lombok.*;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WorkScheduleRequest {
    private Integer employeeId;
    private Integer shiftId;
    private LocalDate workingDate;
    private String note;
    private Boolean status;
}
