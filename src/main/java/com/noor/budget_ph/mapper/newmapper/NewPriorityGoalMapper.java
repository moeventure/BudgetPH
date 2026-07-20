package com.noor.budget_ph.mapper.newmapper;

import com.noor.budget_ph.dto.createdto.NewPriorityGoalDTO;
import com.noor.budget_ph.model.PriorityGoal;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface NewPriorityGoalMapper {
    NewPriorityGoalDTO toPriorityGoalDTO(PriorityGoal priorityGoal);

    List<NewPriorityGoalDTO> toPriorityGoalDTOs(List<PriorityGoal> priorityGoals);

    @Mapping(target = "priorityGoalId", ignore = true)
    PriorityGoal toPriorityGoal(NewPriorityGoalDTO newPriorityGoalDTO);
}
