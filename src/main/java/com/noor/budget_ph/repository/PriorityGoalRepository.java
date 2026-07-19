package com.noor.budget_ph.repository;

import com.noor.budget_ph.model.PriorityGoal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PriorityGoalRepository extends JpaRepository<PriorityGoal, Integer> {
    List<PriorityGoal> findByUserGoalUsername(String name);

    PriorityGoal findByUserGoalUsernameAndPriorityGoalId(String username, Long id);
}
