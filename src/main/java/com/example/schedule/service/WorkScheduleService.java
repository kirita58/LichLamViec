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

    public List<WorkScheduleResponse> getSchedules(Long employeeId, LocalDate workingDate) {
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
                .build();

        return mapToResponse(workScheduleRepository.save(schedule));
    }

    @Transactional
    public WorkScheduleResponse updateSchedule(Long id, WorkScheduleRequest request) {
        WorkSchedule schedule = workScheduleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Work schedule not found"));

        Employee employee = employeeRepository.findById(request.getEmployeeId())
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));
        Shift shift = shiftRepository.findById(request.getShiftId())
                .orElseThrow(() -> new ResourceNotFoundException("Shift not found"));

        schedule.setEmployee(employee);
        schedule.setShift(shift);
        schedule.setWorkingDate(request.getWorkingDate());

        return mapToResponse(workScheduleRepository.save(schedule));
    }

    @Transactional
    public void deleteSchedule(Long id) {
        if (!workScheduleRepository.existsById(id)) {
            throw new ResourceNotFoundException("Work schedule not found");
        }
        workScheduleRepository.deleteById(id);
    }

    private WorkScheduleResponse mapToResponse(WorkSchedule schedule) {
        return WorkScheduleResponse.builder()
                .id(schedule.getId())
                .employeeName(schedule.getEmployee().getName())
                .shiftName(schedule.getShift().getName())
                .timeRange(schedule.getShift().getTimeRange())
                .workingDate(schedule.getWorkingDate())
                .build();
    }
}
