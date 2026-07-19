package com.noor.budget_ph.mapper;

import com.noor.budget_ph.dto.ExpenseDTO;
import com.noor.budget_ph.dto.IncomeDTO;
import com.noor.budget_ph.model.Expense;
import com.noor.budget_ph.model.Income;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface IncomeMapper {
    IncomeDTO toDTO(Income income);

    Income toEntity(IncomeDTO dto);

    List<IncomeDTO> toDTOList(List<Income> incomeList);
}
