package com.noor.budget_ph.repository;

import com.noor.budget_ph.model.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Integer> {
    public List<Expense> findByUserExpenseUsername(String name);

    Optional<Expense> findByUserExpenseUsernameAndExpenseId(String name, Long id);

}
