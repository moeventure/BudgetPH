package com.noor.budget_ph.mapper.newmapper;

import com.noor.budget_ph.dto.createdto.NewDebtLogDTO;
import com.noor.budget_ph.model.DebtLog;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface NewDebtLogMapper {
    NewDebtLogDTO toDebtLogDTO(DebtLog debtLog);
    List<NewDebtLogDTO> toDebtLogDTOs(List<DebtLog> debtLogs);
    @Mapping(target = "debtLogId", ignore = true)
    DebtLog toDebtLog(NewDebtLogDTO newDebtLogDTO);
}
