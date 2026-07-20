package com.noor.budget_ph.mapper.responsemapper;

import com.noor.budget_ph.dto.responsedto.PriorityGoalLogDTO;
import com.noor.budget_ph.dto.updatedto.UpdatePriorityGoalLogDTO;
import com.noor.budget_ph.model.PriorityGoalLog;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PriorityGoalLogMapper {
    PriorityGoalLogDTO toDTO(PriorityGoalLog priorityGoalLog);

    PriorityGoalLog toEntity(PriorityGoalLogDTO dto);

    List<PriorityGoalLogDTO> toDTOList(List<PriorityGoalLog> priorityGoalLogList);

    @BeanMapping(nullValuePropertyMappingStrategy =
            NullValuePropertyMappingStrategy.IGNORE)
    void updateGoalLogFromDto(
            UpdatePriorityGoalLogDTO dto,
            @MappingTarget PriorityGoalLog entity
    );
}
