package com.noor.budget_ph.service;

import com.noor.budget_ph.dto.responsedto.ExpenseDTO;
import com.noor.budget_ph.dto.updatedto.UpdateExpenseDTO;
import com.noor.budget_ph.mapper.responsemapper.ExpenseMapper;
import com.noor.budget_ph.model.Expense;
import com.noor.budget_ph.model.User;
import com.noor.budget_ph.repository.CategoryRepository;
import com.noor.budget_ph.repository.ExpenseRepository;
import com.noor.budget_ph.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.InputMismatchException;
import java.util.List;

@Service
public class ExpenseService {
    @Autowired
    UserRepository userRepository;
    @Autowired
    ExpenseRepository expenseRepository;
    @Autowired
    CategoryRepository categoryRepository;
    @Autowired
    ExpenseMapper expenseMapper;

    public List<ExpenseDTO> getExpenseList(String name){
        return expenseMapper.toDTOList(expenseRepository.findByUserExpenseUsername(name));
    }

    public void createExpense(Expense expense, String name){
        User user = userRepository.findByUsername(name);
        if(user == null){
            throw new NullPointerException("Username doesn't exist");
        }
        if(categoryRepository.existsByCategoryIdAndType(expense.getCategoryId(), "Income")){
            throw new InputMismatchException("Category type selected is Income");
        }
        expense.setCreatedAt(LocalDateTime.now());
        expense.setUpdatedAt(LocalDateTime.now());
        expense.setUpdatedBy(name);
        expense.setCreatedBy(name);
        expense.setUserExpense(user);
        expenseRepository.save(expense);
    }

    public void updateExpense(UpdateExpenseDTO updateExpenseDTO, String name, Long id){
        Expense expense = expenseRepository.findByUserExpenseUsernameAndExpenseId(name, id).orElseThrow(() -> new RuntimeException("Expense does not exist"));
        if(categoryRepository.existsByCategoryIdAndType(updateExpenseDTO.getCategoryId(), "Income")){
            throw new RuntimeException("Category type selected is Income");
        }
        expenseMapper.updateExpenseFromDto(updateExpenseDTO, expense);
        expense.setUpdatedAt(LocalDateTime.now());
        expense.setUpdatedBy(name);
        expenseRepository.save(expense);
    }
}
