package com.noor.budget_ph.mapper.responsemapper;

import com.noor.budget_ph.dto.responsedto.ExpenseDTO;
import com.noor.budget_ph.dto.updatedto.UpdateExpenseDTO;
import com.noor.budget_ph.model.Expense;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ExpenseMapper {

    ExpenseDTO toDTO(Expense expense);

    Expense toEntity(ExpenseDTO dto);

    List<ExpenseDTO> toDTOList(List<Expense> expenses);

    @BeanMapping(nullValuePropertyMappingStrategy =
            NullValuePropertyMappingStrategy.IGNORE)
    void updateExpenseFromDto(
            UpdateExpenseDTO dto,
            @MappingTarget Expense entity
    );
}
