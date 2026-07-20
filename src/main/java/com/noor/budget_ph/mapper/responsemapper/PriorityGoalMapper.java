package com.noor.budget_ph.mapper.responsemapper;

import com.noor.budget_ph.dto.responsedto.PriorityGoalDTO;
import com.noor.budget_ph.dto.updatedto.UpdatePriorityGoalDTO;
import com.noor.budget_ph.model.PriorityGoal;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PriorityGoalMapper {
    PriorityGoalDTO toDTO(PriorityGoal priorityGoal);

    PriorityGoal toEntity(PriorityGoalDTO dto);

    List<PriorityGoalDTO> toDTOList(List<PriorityGoal> priorityGoalList);

    @BeanMapping(nullValuePropertyMappingStrategy =
            NullValuePropertyMappingStrategy.IGNORE)
    void updateGoalFromDto(
            UpdatePriorityGoalDTO dto,
            @MappingTarget PriorityGoal entity
    );
}
