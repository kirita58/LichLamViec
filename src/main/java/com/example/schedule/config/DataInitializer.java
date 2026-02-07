package com.example.schedule.config;

import com.example.schedule.model.Employee;
import com.example.schedule.model.Role;
import com.example.schedule.model.Shift;
import com.example.schedule.repository.EmployeeRepository;
import com.example.schedule.repository.RoleRepository;
import com.example.schedule.repository.ShiftRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalTime;
import java.util.Arrays;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final EmployeeRepository employeeRepository;
    private final ShiftRepository shiftRepository;
    private final RoleRepository roleRepository;

    @Override
    public void run(String... args) {
        Role adminRole = null;
        if (roleRepository.count() == 0) {
            adminRole = Role.builder().name("Admin").build();
            roleRepository.save(adminRole);
        } else {
            adminRole = roleRepository.findAll().get(0);
        }

        if (employeeRepository.count() == 0) {
            Employee emp1 = Employee.builder()
                    .fullName("Nguyễn Việt Khoa")
                    .username("khoanv")
                    .password("password")
                    .role(adminRole)
                    .build();
            Employee emp2 = Employee.builder()
                    .fullName("Nguyễn Mai Anh")
                    .username("anhnm")
                    .password("password")
                    .role(adminRole)
                    .build();
            Employee emp3 = Employee.builder()
                    .fullName("Trần Văn B")
                    .username("btv")
                    .password("password")
                    .role(adminRole)
                    .build();
            employeeRepository.saveAll(Arrays.asList(emp1, emp2, emp3));
        }

        if (shiftRepository.count() == 0) {
            Shift s1 = Shift.builder()
                    .name("Sáng")
                    .startTime(LocalTime.of(8, 0))
                    .endTime(LocalTime.of(15, 0))
                    .build();
            Shift s2 = Shift.builder()
                    .name("Chiều")
                    .startTime(LocalTime.of(15, 0))
                    .endTime(LocalTime.of(22, 0))
                    .build();
            shiftRepository.saveAll(Arrays.asList(s1, s2));
        }
    }
}
