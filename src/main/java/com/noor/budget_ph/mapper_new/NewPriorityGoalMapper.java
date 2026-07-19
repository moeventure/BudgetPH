package com.noor.budget_ph.mapper_new;

import com.noor.budget_ph.dto.PriorityGoalDTO;
import com.noor.budget_ph.dto_new.NewPriorityGoalDTO;
import com.noor.budget_ph.dto_new.NewPriorityGoalLogDTO;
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
