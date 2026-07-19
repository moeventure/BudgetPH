package com.noor.budget_ph.mapper;

import com.noor.budget_ph.dto.PriorityGoalDTO;
import com.noor.budget_ph.model.PriorityGoal;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PriorityGoalMapper {
    PriorityGoalDTO toDTO(PriorityGoal priorityGoal);

    PriorityGoal toEntity(PriorityGoalDTO dto);

    List<PriorityGoalDTO> toDTOList(List<PriorityGoal> priorityGoalList);
}
