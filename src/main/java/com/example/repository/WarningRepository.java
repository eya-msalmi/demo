package com.example.repository;

import com.example.entity.Warning;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface WarningRepository extends JpaRepository<Warning, Long> {
    List<Warning> findByEmployeeId(Long employeeId);
}
