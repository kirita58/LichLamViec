package com.example.schedule.dto;

import lombok.*;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WorkScheduleRequest {
    private Long employeeId;
    private Long shiftId;
    private LocalDate workingDate;
}
