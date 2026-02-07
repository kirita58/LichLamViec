package com.example.schedule.repository;

import com.example.schedule.model.Employee;
import com.example.schedule.model.Role;
import com.example.schedule.model.Shift;
import com.example.schedule.model.WorkSchedule;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.LocalDate;
import java.time.LocalTime;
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

    @Autowired
    private RoleRepository roleRepository;

    @Test
    void testFindByFilters() {
        Role role = roleRepository.save(Role.builder().name("Test Role").build());
        Employee emp = employeeRepository.save(Employee.builder()
                .fullName("Test Employee")
                .username("test")
                .password("pass")
                .role(role)
                .build());
        Shift shift = shiftRepository.save(Shift.builder()
                .name("Test Shift")
                .startTime(LocalTime.of(10, 0))
                .endTime(LocalTime.of(12, 0))
                .build());
        LocalDate date = LocalDate.of(2025, 8, 10);

        workScheduleRepository.save(WorkSchedule.builder()
                .employee(emp)
                .shift(shift)
                .workingDate(date)
                .build());

        // Test filter by employee
        List<WorkSchedule> results = workScheduleRepository.findByFilters(emp.getId(), null);
        assertThat(results).hasSize(1);
        assertThat(results.get(0).getEmployee().getFullName()).isEqualTo("Test Employee");

        // Test filter by date
        results = workScheduleRepository.findByFilters(null, date);
        assertThat(results).hasSize(1);
        assertThat(results.get(0).getWorkingDate()).isEqualTo(date);

        // Test filter by both
        results = workScheduleRepository.findByFilters(emp.getId(), date);
        assertThat(results).hasSize(1);

        // Test filter no results
        results = workScheduleRepository.findByFilters(999, null);
        assertThat(results).isEmpty();
    }
}
