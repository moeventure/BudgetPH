package com.noor.budget_ph.mapper.newmapper;

import com.noor.budget_ph.dto.createdto.NewPriorityGoalLogDTO;
import com.noor.budget_ph.model.PriorityGoalLog;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface NewPriorityGoalLogMapper {
    NewPriorityGoalLogDTO toPriorityGoalLogDTO(PriorityGoalLog priorityGoalLog);

    List<NewPriorityGoalLogDTO> toPriorityGoalLogDTOs(List<PriorityGoalLog> priorityGoalLogs);

    @Mapping(target = "priorityGoalLogId", ignore = true)
    PriorityGoalLog toPriorityGoalLog(NewPriorityGoalLogDTO newPriorityGoalLogDTO);
}
