package com.example.schedule.repository;

import com.example.schedule.model.WorkSchedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface WorkScheduleRepository extends JpaRepository<WorkSchedule, Integer> {
    @Query("SELECT ws FROM WorkSchedule ws " +
           "WHERE (:employeeId IS NULL OR ws.employee.id = :employeeId) " +
           "AND (:workingDate IS NULL OR ws.workingDate = :workingDate) " +
           "AND ws.isDeleted = false")
    List<WorkSchedule> findByFilters(@Param("employeeId") Integer employeeId,
                                    @Param("workingDate") LocalDate workingDate);
}
