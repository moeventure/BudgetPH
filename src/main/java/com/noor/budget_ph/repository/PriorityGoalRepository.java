package com.noor.budget_ph.repository;

import com.noor.budget_ph.model.PriorityGoal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PriorityGoalRepository extends JpaRepository<PriorityGoal, Integer> {
    List<PriorityGoal> findByUserGoalUsername(String name);

    Optional<PriorityGoal> findByUserGoalUsernameAndPriorityGoalId(String username, Long id);

    Optional<PriorityGoal> findByUserGoalUsernameAndPriorityGoalIdAndLastDeletedIsNotNull(String username, Long id);

}
