package com.noor.budget_ph.mapper.newmapper;

import com.noor.budget_ph.dto.createdto.NewIncomeDTO;
import com.noor.budget_ph.model.Income;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface NewIncomeMapper {
    NewIncomeDTO toIncomeDTO(Income income);
    List<NewIncomeDTO> toIncomeDTOs(List<Income> incomes);

    @Mapping(target = "incomeId", ignore = true)
    Income toIncome(NewIncomeDTO newIncomeDTO);
}
