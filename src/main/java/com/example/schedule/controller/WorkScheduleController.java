package com.example.schedule.controller;

import com.example.schedule.dto.WorkScheduleRequest;
import com.example.schedule.dto.WorkScheduleResponse;
import com.example.schedule.service.WorkScheduleService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/schedules")
@RequiredArgsConstructor
@CrossOrigin(origins = "*") // For demo purposes
public class WorkScheduleController {

    private final WorkScheduleService workScheduleService;

    @GetMapping
    public List<WorkScheduleResponse> getSchedules(
            @RequestParam(required = false) Integer employeeId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate workingDate) {
        return workScheduleService.getSchedules(employeeId, workingDate);
    }

    @PostMapping
    public ResponseEntity<WorkScheduleResponse> createSchedule(@RequestBody WorkScheduleRequest request) {
        return ResponseEntity.ok(workScheduleService.createSchedule(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<WorkScheduleResponse> updateSchedule(@PathVariable Integer id, @RequestBody WorkScheduleRequest request) {
        return ResponseEntity.ok(workScheduleService.updateSchedule(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSchedule(@PathVariable Integer id) {
        workScheduleService.deleteSchedule(id);
        return ResponseEntity.noContent().build();
    }
}
