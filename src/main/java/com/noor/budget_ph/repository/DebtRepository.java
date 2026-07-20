package com.noor.budget_ph.repository;

import com.noor.budget_ph.model.Debt;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface DebtRepository extends JpaRepository<Debt, Integer> {

    Optional<Debt> findByUserDebtUsernameAndDebtId(String name, Long id);
    List<Debt> findByUserDebtUsernameAndLastDeletedIsNull(String name);
    Optional<Debt> findByUserDebtUsernameAndDebtIdAndLastDeletedIsNotNull(String username, Long id);
    Optional<Debt> findByUserDebtUsernameAndDebtIdAndLastDeletedIsNull(String username, Long id);

}
