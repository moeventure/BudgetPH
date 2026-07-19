package com.noor.budget_ph.service;

import com.noor.budget_ph.dto.IncomeDTO;
import com.noor.budget_ph.mapper.IncomeMapper;
import com.noor.budget_ph.model.Income;
import com.noor.budget_ph.model.User;
import com.noor.budget_ph.repository.CategoryRepository;
import com.noor.budget_ph.repository.IncomeRepository;
import com.noor.budget_ph.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.InputMismatchException;
import java.util.List;

@Service
public class IncomeService {
    @Autowired
    IncomeRepository incomeRepository;
    @Autowired
    UserRepository userRepository;
    @Autowired
    CategoryRepository categoryRepository;
    @Autowired
    IncomeMapper incomeMapper;

    public List<IncomeDTO> getIncomeList(String name){
        return incomeMapper.toDTOList(incomeRepository.findByUserIncomeUsername(name));
    }

    public void createIncome(Income income, String name){
        User user = userRepository.findByUsername(name);
        if(user == null){
            throw new NullPointerException("Username doesn't exist");
        }
        if(categoryRepository.existsByCategoryIdAndType(income.getCategoryId(), "Expense")){
            throw new InputMismatchException("Category type selected is Expense");
        }
        income.setCreatedAt(LocalDateTime.now());
        income.setUpdatedAt(LocalDateTime.now());
        income.setUpdatedBy(name);
        income.setCreatedBy(name);
        income.setUserIncome(user);
        incomeRepository.save(income);
    }

}
