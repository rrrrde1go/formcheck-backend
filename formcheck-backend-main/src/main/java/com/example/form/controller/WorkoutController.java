package com.example.form.controller;

import com.example.form.dto.WorkoutRequest;
import com.example.form.entity.WorkoutResult;
import com.example.form.service.WorkoutService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class WorkoutController {

    private final WorkoutService service;

    public WorkoutController(WorkoutService service) {
        this.service = service;
    }

    @PostMapping("/workouts")
    public void save(@RequestBody WorkoutRequest request) {
        System.out.println("RECEIVED: " + request.getExercise());
        service.saveWorkout(request);
    }

    @GetMapping("/workouts")
    public List<WorkoutResult> getAll() {
        return service.getAllWorkouts();
    }
}
