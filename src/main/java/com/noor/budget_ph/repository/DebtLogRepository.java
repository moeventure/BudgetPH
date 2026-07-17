package com.noor.budget_ph.repository;

import com.noor.budget_ph.model.DebtLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DebtLogRepository extends JpaRepository<DebtLog, Integer> {
    List<DebtLog> findByDebtDebtId(int id);

}
