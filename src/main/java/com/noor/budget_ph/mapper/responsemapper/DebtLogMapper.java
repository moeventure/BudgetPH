package com.noor.budget_ph.mapper.responsemapper;

import com.noor.budget_ph.dto.responsedto.DebtDTO;
import com.noor.budget_ph.dto.responsedto.DebtLogDTO;
import com.noor.budget_ph.dto.updatedto.UpdateDebtLogDTO;
import com.noor.budget_ph.model.DebtLog;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import java.util.List;

@Mapper(componentModel = "spring")
public interface DebtLogMapper {
    DebtLogDTO toDTO(DebtLog debtLog);

    DebtLog toEntity(DebtLogDTO dto);

    List<DebtLogDTO> toDTOList(List<DebtLog> debtLogs);

    @BeanMapping(nullValuePropertyMappingStrategy =
            NullValuePropertyMappingStrategy.IGNORE)
    void updateDebtLogFromDto(
            UpdateDebtLogDTO dto,
            @MappingTarget DebtLog entity
    );
}
