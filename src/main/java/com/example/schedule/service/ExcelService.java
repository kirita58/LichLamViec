package com.example.schedule.service;

import com.example.schedule.model.Employee;
import com.example.schedule.model.Shift;
import com.example.schedule.model.WorkSchedule;
import com.example.schedule.repository.EmployeeRepository;
import com.example.schedule.repository.ShiftRepository;
import com.example.schedule.repository.WorkScheduleRepository;
import lombok.RequiredArgsConstructor;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ExcelService {

    private final WorkScheduleRepository workScheduleRepository;
    private final EmployeeRepository employeeRepository;
    private final ShiftRepository shiftRepository;

    @Transactional
    public void importExcel(MultipartFile file) throws IOException {
        try (Workbook workbook = new XSSFWorkbook(file.getInputStream())) {
            Sheet sheet = workbook.getSheetAt(0);
            Iterator<Row> rows = sheet.iterator();

            // Skip header
            if (rows.hasNext()) {
                rows.next();
            }

            List<WorkSchedule> schedules = new ArrayList<>();

            while (rows.hasNext()) {
                Row row = rows.next();

                String employeeName = getCellValueAsString(row.getCell(0));
                String shiftName = getCellValueAsString(row.getCell(1));
                Cell dateCell = row.getCell(2);

                if (employeeName == null || employeeName.isBlank() || shiftName == null || dateCell == null) continue;

                LocalDate workingDate;
                if (dateCell.getCellType() == CellType.NUMERIC && DateUtil.isCellDateFormatted(dateCell)) {
                    workingDate = dateCell.getDateCellValue().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
                } else {
                    // Fallback or skip if not a date
                    continue;
                }

                Employee employee = employeeRepository.findByName(employeeName)
                        .orElseGet(() -> employeeRepository.save(Employee.builder().name(employeeName).build()));

                Shift shift = shiftRepository.findByName(shiftName)
                        .orElseGet(() -> shiftRepository.save(Shift.builder().name(shiftName).timeRange("Default").build()));

                WorkSchedule schedule = WorkSchedule.builder()
                        .employee(employee)
                        .shift(shift)
                        .workingDate(workingDate)
                        .build();

                schedules.add(schedule);
            }

            workScheduleRepository.saveAll(schedules);
        }
    }

    private String getCellValueAsString(Cell cell) {
        if (cell == null) return null;
        return switch (cell.getCellType()) {
            case STRING -> cell.getStringCellValue();
            case NUMERIC -> String.valueOf((int) cell.getNumericCellValue());
            default -> null;
        };
    }
}
