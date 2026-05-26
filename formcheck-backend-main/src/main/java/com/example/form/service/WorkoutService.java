package com.example.form.service;

import com.example.form.dto.WorkoutRequest;
import com.example.form.entity.WorkoutResult;
import com.example.form.repository.WorkoutRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WorkoutService {

    private final WorkoutRepository repo;

    public WorkoutService(WorkoutRepository repo) {
        this.repo = repo;
    }

    public void saveWorkout(WorkoutRequest req) {
        WorkoutResult entity = new WorkoutResult(
                null,
                req.getExercise(),
                req.getReps(),
                req.getMinAngle(),
                req.getAvgAngle(),
                System.currentTimeMillis()
        );
        repo.save(entity);
    }

    public List<WorkoutResult> getAllWorkouts() {
        return repo.findAllByOrderByTimestampDesc();
    }
}
