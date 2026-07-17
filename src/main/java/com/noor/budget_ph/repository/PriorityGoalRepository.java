package com.noor.budget_ph.repository;

import com.noor.budget_ph.model.PriorityGoal;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PriorityGoalRepository extends JpaRepository<PriorityGoal, Integer> {
    List<PriorityGoal> findByUserGoalUsername(String name);
}
