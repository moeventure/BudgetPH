package com.noor.budget_ph.mapper.responsemapper;

import com.noor.budget_ph.dto.responsedto.IncomeDTO;
import com.noor.budget_ph.dto.updatedto.UpdateIncomeDTO;
import com.noor.budget_ph.model.Income;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring")
public interface IncomeMapper {
    IncomeDTO toDTO(Income income);

    Income toEntity(IncomeDTO dto);

    List<IncomeDTO> toDTOList(List<Income> incomeList);

    @BeanMapping(nullValuePropertyMappingStrategy =
            NullValuePropertyMappingStrategy.IGNORE)
    void updateIncomeFromDto(
            UpdateIncomeDTO dto,
            @MappingTarget Income entity
    );
}
