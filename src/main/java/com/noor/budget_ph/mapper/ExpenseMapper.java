package com.noor.budget_ph.mapper;

import com.noor.budget_ph.dto.ExpenseDTO;
import com.noor.budget_ph.model.Expense;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ExpenseMapper {

    ExpenseDTO toDTO(Expense expense);

    Expense toEntity(ExpenseDTO dto);

    List<ExpenseDTO> toDTOList(List<Expense> expenses);
}
