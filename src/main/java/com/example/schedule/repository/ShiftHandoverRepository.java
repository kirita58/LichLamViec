package com.example.schedule.repository;

import com.example.schedule.model.ShiftHandover;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ShiftHandoverRepository extends JpaRepository<ShiftHandover, Integer> {
}
