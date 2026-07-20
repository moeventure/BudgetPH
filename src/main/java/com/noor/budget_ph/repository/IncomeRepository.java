package com.noor.budget_ph.repository;

import com.noor.budget_ph.model.Income;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface IncomeRepository extends JpaRepository<Income, Integer> {
    List<Income> findByUserIncomeUsername(String name);

    Optional<Income> findByUserIncomeUsernameAndIncomeId(String name, Long id);
}
