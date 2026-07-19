package com.noor.budget_ph.mapper;

import com.noor.budget_ph.dto.PriorityGoalLogDTO;
import com.noor.budget_ph.model.PriorityGoalLog;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PriorityGoalLogMapper {
    PriorityGoalLogDTO toDTO(PriorityGoalLog priorityGoalLog);

    PriorityGoalLog toEntity(PriorityGoalLogDTO dto);

    List<PriorityGoalLogDTO> toDTOList(List<PriorityGoalLog> priorityGoalLogList);
}
