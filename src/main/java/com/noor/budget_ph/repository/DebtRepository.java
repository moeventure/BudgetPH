package com.noor.budget_ph.repository;

import com.noor.budget_ph.model.Debt;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DebtRepository extends JpaRepository<Debt, Integer> {
    List<Debt> findByUserDebtUsername(String name);

}
