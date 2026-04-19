package com.fitonfit.model;

import lombok.Data;
import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "progress")
@Data
public class Progress {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    private LocalDate date;
    private String workoutType;
    private Integer duration; // in minutes
    private Integer caloriesBurned;
    private String exerciseName;
    private Integer sets;
    private Integer reps;
    private Double weight;
    
    // Nutrition tracking
    private String mealType;
    private String foodName;
    private Integer calories;
    private Double protein;
    private Double carbs;
    private Double fats;
}