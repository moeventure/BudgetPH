package com.noor.budget_ph.mapper.newmapper;

import com.noor.budget_ph.dto.createdto.NewExpenseDTO;
import com.noor.budget_ph.model.Expense;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface NewExpenseMapper {
    NewExpenseDTO toExpenseDTO(Expense expense);
    List<NewExpenseDTO> toExpenseDTOs(List<Expense> expenses);

    @Mapping(target = "expenseId", ignore = true)
    Expense toExpense(NewExpenseDTO newExpenseDTO);
}
