package com.example.schedule.controller;

import com.example.schedule.model.Shift;
import com.example.schedule.repository.ShiftRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/shifts")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ShiftController {
    private final ShiftRepository shiftRepository;

    @GetMapping
    public List<Shift> getShifts() {
        return shiftRepository.findAll();
    }
}
