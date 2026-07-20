package com.noor.budget_ph.mapper.responsemapper;

import com.noor.budget_ph.dto.responsedto.DebtDTO;
import com.noor.budget_ph.dto.updatedto.UpdateDebtDTO;
import com.noor.budget_ph.model.Debt;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import java.util.List;

@Mapper(componentModel = "spring")
public interface DebtMapper {
    DebtDTO toDTO(Debt debt);

    Debt toEntity(DebtDTO dto);

    List<DebtDTO> toDTOList(List<Debt> debts);

    @BeanMapping(nullValuePropertyMappingStrategy =
            NullValuePropertyMappingStrategy.IGNORE)
    void updateDebtFromDto(
            UpdateDebtDTO dto,
            @MappingTarget Debt entity
    );
}
