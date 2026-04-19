package com.fitonfit.controller;

import com.fitonfit.model.Progress;
import com.fitonfit.model.User;
import com.fitonfit.service.ProgressService;
import com.fitonfit.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/progress")
@CrossOrigin(origins = {"http://127.0.0.1:5500", "http://localhost:5500"})
public class ProgressController {
    
    @Autowired
    private ProgressService progressService;
    
    @Autowired
    private UserService userService;
    
    @PostMapping("/workout")
    public ResponseEntity<?> logWorkout(@RequestBody Map<String, Object> workoutData) {
        Map<String, String> response = new HashMap<>();
        
        Long userId = Long.parseLong(workoutData.get("userId").toString());
        Optional<User> userOpt = userService.findById(userId);
        
        if (userOpt.isPresent()) {
            Progress progress = new Progress();
            progress.setUser(userOpt.get());
            progress.setWorkoutType(workoutData.get("workoutType").toString());
            progress.setDuration(Integer.parseInt(workoutData.get("duration").toString()));
            progress.setCaloriesBurned(Integer.parseInt(workoutData.get("caloriesBurned").toString()));
            progress.setExerciseName(workoutData.get("exerciseName").toString());
            progress.setSets(Integer.parseInt(workoutData.get("sets").toString()));
            progress.setReps(Integer.parseInt(workoutData.get("reps").toString()));
            progress.setWeight(Double.parseDouble(workoutData.get("weight").toString()));
            
            Progress saved = progressService.logWorkout(progress);
            response.put("message", "Workout logged successfully!");
            response.put("progressId", saved.getId().toString());
            return ResponseEntity.ok(response);
        } else {
            response.put("error", "User not found!");
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    @PostMapping("/nutrition")
    public ResponseEntity<?> logMeal(@RequestBody Map<String, Object> mealData) {
        Map<String, String> response = new HashMap<>();
        
        Long userId = Long.parseLong(mealData.get("userId").toString());
        Optional<User> userOpt = userService.findById(userId);
        
        if (userOpt.isPresent()) {
            Progress progress = new Progress();
            progress.setUser(userOpt.get());
            progress.setMealType(mealData.get("mealType").toString());
            progress.setFoodName(mealData.get("foodName").toString());
            progress.setCalories(Integer.parseInt(mealData.get("calories").toString()));
            progress.setProtein(Double.parseDouble(mealData.get("protein").toString()));
            progress.setCarbs(Double.parseDouble(mealData.get("carbs").toString()));
            progress.setFats(Double.parseDouble(mealData.get("fats").toString()));
            
            Progress saved = progressService.logMeal(progress);
            response.put("message", "Meal logged successfully!");
            response.put("progressId", saved.getId().toString());
            return ResponseEntity.ok(response);
        } else {
            response.put("error", "User not found!");
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getUserProgress(@PathVariable Long userId) {
        Optional<User> userOpt = userService.findById(userId);
        if (userOpt.isPresent()) {
            List<Progress> progress = progressService.getUserProgress(userOpt.get());
            return ResponseEntity.ok(progress);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/user/{userId}/weekly")
    public ResponseEntity<?> getWeeklyProgress(@PathVariable Long userId) {
        Optional<User> userOpt = userService.findById(userId);
        if (userOpt.isPresent()) {
            List<Progress> progress = progressService.getWeeklyProgress(userOpt.get());
            return ResponseEntity.ok(progress);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/user/{userId}/monthly")
    public ResponseEntity<?> getMonthlyProgress(@PathVariable Long userId) {
        Optional<User> userOpt = userService.findById(userId);
        if (userOpt.isPresent()) {
            List<Progress> progress = progressService.getMonthlyProgress(userOpt.get());
            return ResponseEntity.ok(progress);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}