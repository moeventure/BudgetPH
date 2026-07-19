package com.noor.budget_ph.repository;

import com.noor.budget_ph.model.BaseEntity;
import com.noor.budget_ph.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Integer> {
    Category findByCategoryId(Long id);

    Category findByCategoryIdAndType(Long id, String type);

    boolean existsByCategoryIdAndType(Long id, String type);
}
