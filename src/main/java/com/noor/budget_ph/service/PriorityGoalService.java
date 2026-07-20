package com.noor.budget_ph.service;

import com.noor.budget_ph.dto.deletedto.DeletePriorityGoalDTO;
import com.noor.budget_ph.dto.deletedto.DeletePriorityGoalLogDTO;
import com.noor.budget_ph.dto.responsedto.PriorityGoalDTO;
import com.noor.budget_ph.dto.responsedto.PriorityGoalLogDTO;
import com.noor.budget_ph.dto.updatedto.UpdatePriorityGoalDTO;
import com.noor.budget_ph.dto.updatedto.UpdatePriorityGoalLogDTO;
import com.noor.budget_ph.mapper.responsemapper.PriorityGoalLogMapper;
import com.noor.budget_ph.mapper.responsemapper.PriorityGoalMapper;
import com.noor.budget_ph.model.PriorityGoal;
import com.noor.budget_ph.model.PriorityGoalLog;
import com.noor.budget_ph.model.User;
import com.noor.budget_ph.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class PriorityGoalService {
    @Autowired
    PriorityGoalRepository priorityGoalRepository;
    @Autowired
    UserRepository userRepository;
    @Autowired
    PriorityGoalMapper priorityGoalMapper;

    public List<PriorityGoalDTO> getPriorityGoalList(String name){
        return priorityGoalMapper.toDTOList(priorityGoalRepository.findByUserGoalUsername(name));
    }

    public void createPriorityGoal(PriorityGoal goal, String name){
        User user = userRepository.findByUsername(name);
        if(user == null){
            throw new RuntimeException("Username doesn't exist");
        }
        goal.setCreatedAt(LocalDateTime.now());
        goal.setUpdatedAt(LocalDateTime.now());
        goal.setUpdatedBy(name);
        goal.setCreatedBy(name);
        goal.setUserGoal(user);
        priorityGoalRepository.save(goal);
    }

    public void updateGoal(UpdatePriorityGoalDTO updatePriorityGoalDTO, String name, Long id) {
        PriorityGoal goal = priorityGoalRepository.findByUserGoalUsernameAndPriorityGoalId(name, id).orElseThrow(() -> new RuntimeException("Priority Goal does not exist"));
        priorityGoalMapper.updateGoalFromDto(updatePriorityGoalDTO, goal);
        goal.setUpdatedAt(LocalDateTime.now());
        goal.setUpdatedBy(name);
        priorityGoalRepository.save(goal);
    }

    public void softDeleteGoals(String name, Long id){
        PriorityGoal goal = priorityGoalRepository.findByUserGoalUsernameAndPriorityGoalId(name, id).orElseThrow(() -> new RuntimeException("Priority Goal log does not exist"));
        goal.setLastDeleted(LocalDate.now());
        goal.setUpdatedAt(LocalDateTime.now());
        goal.setUpdatedBy(name);
        priorityGoalRepository.save(goal);
    }

    public void permanentDeleteLog(String name, Long id){
        PriorityGoal goal = priorityGoalRepository.findByUserGoalUsernameAndPriorityGoalIdAndLastDeletedIsNotNull(name, id).orElseThrow(() -> new RuntimeException("Priority Goal does not exist"));
        priorityGoalRepository.delete(goal);
    }

    public void restoreLog(String name, Long id){
        PriorityGoal goal = priorityGoalRepository.findByUserGoalUsernameAndPriorityGoalIdAndLastDeletedIsNotNull(name, id).orElseThrow(() -> new RuntimeException("Priority Goal does not exist"));
        goal.setLastDeleted(null);
        goal.setUpdatedAt(LocalDateTime.now());
        goal.setUpdatedBy(name);
        priorityGoalRepository.save(goal);
    }

    public void softDeleteLogs(String name, DeletePriorityGoalDTO deletePriorityGoalDTO){
        List<PriorityGoal> goals = null;
        for(Long id: deletePriorityGoalDTO.getGoalIds()) {
            goals.add(priorityGoalRepository.findByUserGoalUsernameAndPriorityGoalId(name, id).orElseThrow(() -> new RuntimeException("Priority Goal does not exist")));
            goals.getLast().setLastDeleted(LocalDate.now());
            goals.getLast().setUpdatedAt(LocalDateTime.now());
            goals.getLast().setUpdatedBy(name);
        }
        if(goals == null){
            throw new RuntimeException("No goals were selected for deletion!");
        }
        priorityGoalRepository.saveAll(goals);
    }

    public void permanentDeleteLogs(String name, DeletePriorityGoalDTO deletePriorityGoalDTO){
        List<PriorityGoal> goals = null;
        for(Long id: deletePriorityGoalDTO.getGoalIds()) {
            goals.add(priorityGoalRepository.findByUserGoalUsernameAndPriorityGoalIdAndLastDeletedIsNotNull(name, id).orElseThrow(() -> new RuntimeException("Priority Goal does not exist")));
        }
        if(goals == null){
            throw new RuntimeException("No goals were selected for deletion!");
        }
        priorityGoalRepository.deleteAll(goals);
    }

    public void restoreLogs(String name, DeletePriorityGoalDTO deletePriorityGoalDTO){
        List<PriorityGoal> goals = null;
        for(Long id: deletePriorityGoalDTO.getGoalIds()) {
            goals.add(priorityGoalRepository.findByUserGoalUsernameAndPriorityGoalIdAndLastDeletedIsNotNull(name, id).orElseThrow(() -> new RuntimeException("Priority Goal does not exist")));
            goals.getLast().setLastDeleted(null);
            goals.getLast().setUpdatedAt(LocalDateTime.now());
            goals.getLast().setUpdatedBy(name);
        }
        if(goals == null){
            throw new RuntimeException("No goals were selected for restoration!");
        }
        priorityGoalRepository.saveAll(goals);
    }
}
