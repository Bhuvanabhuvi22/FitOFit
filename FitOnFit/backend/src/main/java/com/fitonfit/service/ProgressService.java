package com.fitonfit.service;

import com.fitonfit.model.Progress;
import com.fitonfit.model.User;
import com.fitonfit.repository.ProgressRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class ProgressService {
    
    @Autowired
    private ProgressRepository progressRepository;
    
    public Progress logWorkout(Progress progress) {
        progress.setDate(LocalDate.now());
        return progressRepository.save(progress);
    }
    
    public Progress logMeal(Progress progress) {
        progress.setDate(LocalDate.now());
        return progressRepository.save(progress);
    }
    
    public List<Progress> getUserProgress(User user) {
        return progressRepository.findByUserOrderByDateDesc(user);
    }
    
    public List<Progress> getWeeklyProgress(User user) {
        LocalDate endDate = LocalDate.now();
        LocalDate startDate = endDate.minusDays(7);
        return progressRepository.findByUserAndDateBetween(user, startDate, endDate);
    }
    
    public List<Progress> getMonthlyProgress(User user) {
        LocalDate endDate = LocalDate.now();
        LocalDate startDate = endDate.minusDays(30);
        return progressRepository.findByUserAndDateBetween(user, startDate, endDate);
    }
}