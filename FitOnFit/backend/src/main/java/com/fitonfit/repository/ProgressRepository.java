package com.fitonfit.repository;

import com.fitonfit.model.Progress;
import com.fitonfit.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface ProgressRepository extends JpaRepository<Progress, Long> {
    List<Progress> findByUserOrderByDateDesc(User user);
    List<Progress> findByUserAndDateBetween(User user, LocalDate startDate, LocalDate endDate);
    List<Progress> findByUserAndWorkoutType(User user, String workoutType);
}