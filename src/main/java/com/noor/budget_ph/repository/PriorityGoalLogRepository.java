package com.noor.budget_ph.repository;

import com.noor.budget_ph.model.DebtLog;
import com.noor.budget_ph.model.PriorityGoalLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PriorityGoalLogRepository extends JpaRepository<PriorityGoalLog, Integer> {
    List<PriorityGoalLog> findByPriorityGoalPriorityGoalId(int id);

}
