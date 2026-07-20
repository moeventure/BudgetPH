package com.noor.budget_ph.repository;

import com.noor.budget_ph.model.DebtLog;
import com.noor.budget_ph.model.PriorityGoalLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface DebtLogRepository extends JpaRepository<DebtLog, Integer> {
    List<DebtLog> findByDebtDebtIdAndLastDeletedIsNull(Long id);
    boolean existsByDebtLogIdAndDebtUserDebtUsername(Long id, String username);
    boolean existsByDebtLogIdAndDebtUserDebtUsernameAndLastDeletedIsNull(Long id, String username);
    Optional<DebtLog> findByDebtLogIdAndDebtUserDebtUsername(Long id, String username);
    Optional<DebtLog> findByDebtLogIdAndDebtUserDebtUsernameAndLastDeletedIsNotNull(Long id, String username);
    Optional<DebtLog> findByDebtLogIdAndDebtUserDebtUsernameAndLastDeletedIsNull(Long id, String username);

}
