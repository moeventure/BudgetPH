package com.noor.budget_ph.mapper.newmapper;

import com.noor.budget_ph.dto.createdto.NewDebtDTO;
import com.noor.budget_ph.model.Debt;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;
@Mapper(componentModel = "spring")
public interface NewDebtMapper {
    NewDebtDTO toDebtDTO(Debt debt);
    List<NewDebtDTO> toDebtLogDTOs(List<Debt> debts);
    @Mapping(target = "debtId", ignore = true)
    Debt toDebt(NewDebtDTO debtDTO);
}
