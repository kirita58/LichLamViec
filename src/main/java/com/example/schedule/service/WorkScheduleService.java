package com.example.schedule.service;

import com.example.schedule.dto.WorkScheduleRequest;
import com.example.schedule.dto.WorkScheduleResponse;
import com.example.schedule.exception.ResourceNotFoundException;
import com.example.schedule.model.Employee;
import com.example.schedule.model.Shift;
import com.example.schedule.model.WorkSchedule;
import com.example.schedule.repository.EmployeeRepository;
import com.example.schedule.repository.ShiftRepository;
import com.example.schedule.repository.WorkScheduleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class WorkScheduleService {

    private final WorkScheduleRepository workScheduleRepository;
    private final EmployeeRepository employeeRepository;
    private final ShiftRepository shiftRepository;

    public List<WorkScheduleResponse> getSchedules(Integer employeeId, LocalDate workingDate) {
        return workScheduleRepository.findByFilters(employeeId, workingDate)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public WorkScheduleResponse createSchedule(WorkScheduleRequest request) {
        Employee employee = employeeRepository.findById(request.getEmployeeId())
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));
        Shift shift = shiftRepository.findById(request.getShiftId())
                .orElseThrow(() -> new ResourceNotFoundException("Shift not found"));

        WorkSchedule schedule = WorkSchedule.builder()
                .employee(employee)
                .shift(shift)
                .workingDate(request.getWorkingDate())
                .note(request.getNote())
                .status(request.getStatus() != null ? request.getStatus() : true)
                .build();

        return mapToResponse(workScheduleRepository.save(schedule));
    }

    @Transactional
    public WorkScheduleResponse updateSchedule(Integer id, WorkScheduleRequest request) {
        WorkSchedule schedule = workScheduleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Work schedule not found"));

        Employee employee = employeeRepository.findById(request.getEmployeeId())
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));
        Shift shift = shiftRepository.findById(request.getShiftId())
                .orElseThrow(() -> new ResourceNotFoundException("Shift not found"));

        schedule.setEmployee(employee);
        schedule.setShift(shift);
        schedule.setWorkingDate(request.getWorkingDate());
        schedule.setNote(request.getNote());
        if (request.getStatus() != null) {
            schedule.setStatus(request.getStatus());
        }

        return mapToResponse(workScheduleRepository.save(schedule));
    }

    @Transactional
    public void deleteSchedule(Integer id) {
        WorkSchedule schedule = workScheduleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Work schedule not found"));
        schedule.setIsDeleted(true);
        workScheduleRepository.save(schedule);
    }

    private WorkScheduleResponse mapToResponse(WorkSchedule schedule) {
        return WorkScheduleResponse.builder()
                .id(schedule.getId())
                .employeeName(schedule.getEmployee().getFullName())
                .shiftName(schedule.getShift().getName())
                .startTime(schedule.getShift().getStartTime())
                .endTime(schedule.getShift().getEndTime())
                .workingDate(schedule.getWorkingDate())
                .note(schedule.getNote())
                .status(schedule.getStatus())
                .build();
    }
}
