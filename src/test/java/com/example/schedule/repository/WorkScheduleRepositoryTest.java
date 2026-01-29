package com.example.schedule.repository;

import com.example.schedule.model.Employee;
import com.example.schedule.model.Shift;
import com.example.schedule.model.WorkSchedule;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class WorkScheduleRepositoryTest {

    @Autowired
    private WorkScheduleRepository workScheduleRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private ShiftRepository shiftRepository;

    @Test
    void testFindByFilters() {
        Employee emp = employeeRepository.save(Employee.builder().name("Test Employee").build());
        Shift shift = shiftRepository.save(Shift.builder().name("Test Shift").timeRange("10h-12h").build());
        LocalDate date = LocalDate.of(2025, 8, 10);

        workScheduleRepository.save(WorkSchedule.builder()
                .employee(emp)
                .shift(shift)
                .workingDate(date)
                .build());

        // Test filter by employee
        List<WorkSchedule> results = workScheduleRepository.findByFilters(emp.getId(), null);
        assertThat(results).hasSize(1);
        assertThat(results.get(0).getEmployee().getName()).isEqualTo("Test Employee");

        // Test filter by date
        results = workScheduleRepository.findByFilters(null, date);
        assertThat(results).hasSize(1);
        assertThat(results.get(0).getWorkingDate()).isEqualTo(date);

        // Test filter by both
        results = workScheduleRepository.findByFilters(emp.getId(), date);
        assertThat(results).hasSize(1);

        // Test filter no results
        results = workScheduleRepository.findByFilters(999L, null);
        assertThat(results).isEmpty();
    }
}
