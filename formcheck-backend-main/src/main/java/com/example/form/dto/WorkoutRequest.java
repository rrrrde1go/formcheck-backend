package com.example.form.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class WorkoutRequest {
    private String exercise;
    private int reps;
    private double minAngle;
    private double avgAngle;
}