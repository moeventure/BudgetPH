package com.noor.budget_ph.repository;

import com.noor.budget_ph.model.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Integer> {
    public List<Expense> findByUserExpenseUsername(String name);

}
