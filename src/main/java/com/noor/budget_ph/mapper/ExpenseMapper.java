package com.noor.budget_ph.mapper;

import com.noor.budget_ph.dto.ExpenseDTO;
import com.noor.budget_ph.model.Expense;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ExpenseMapper {
    ExpenseDTO toExpenseDTO(Expense expense);
    List<ExpenseDTO> toExpenseDTOs(List<Expense> expenses);

    @Mapping(target = "expenseId", ignore = true)
    Expense toExpense(ExpenseDTO expenseDTO);

}
