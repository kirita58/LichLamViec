package com.example.schedule.config;

import com.example.schedule.model.Employee;
import com.example.schedule.model.Shift;
import com.example.schedule.repository.EmployeeRepository;
import com.example.schedule.repository.ShiftRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final EmployeeRepository employeeRepository;
    private final ShiftRepository shiftRepository;

    @Override
    public void run(String... args) {
        if (employeeRepository.count() == 0) {
            Employee emp1 = Employee.builder().name("Nguyễn Việt Khoa").build();
            Employee emp2 = Employee.builder().name("Nguyễn Mai Anh").build();
            Employee emp3 = Employee.builder().name("Trần Văn B").build();
            employeeRepository.saveAll(Arrays.asList(emp1, emp2, emp3));
        }

        if (shiftRepository.count() == 0) {
            Shift s1 = Shift.builder().name("Sáng").timeRange("8h-15h").build();
            Shift s2 = Shift.builder().name("Chiều").timeRange("15h-22h").build();
            shiftRepository.saveAll(Arrays.asList(s1, s2));
        }
    }
}
