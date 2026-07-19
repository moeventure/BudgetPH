package com.noor.budget_ph.repository;

import com.noor.budget_ph.model.DebtLog;
import com.noor.budget_ph.model.PriorityGoalLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PriorityGoalLogRepository extends JpaRepository<PriorityGoalLog, Integer> {
    List<PriorityGoalLog> findByPriorityGoalPriorityGoalId(Long id);
    boolean existsByPriorityGoalLogIdAndPriorityGoalUserGoalUsername(Long id, String username);

}
