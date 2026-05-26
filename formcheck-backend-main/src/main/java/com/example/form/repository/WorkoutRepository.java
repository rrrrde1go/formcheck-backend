package com.example.form.repository;

import com.example.form.entity.WorkoutResult;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WorkoutRepository extends JpaRepository<WorkoutResult, Long> {
    List<WorkoutResult> findAllByOrderByTimestampDesc();
}
