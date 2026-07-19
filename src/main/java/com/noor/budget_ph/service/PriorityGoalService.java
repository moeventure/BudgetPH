package com.noor.budget_ph.service;

import com.noor.budget_ph.dto.IncomeDTO;
import com.noor.budget_ph.dto.PriorityGoalDTO;
import com.noor.budget_ph.dto.PriorityGoalLogDTO;
import com.noor.budget_ph.mapper.PriorityGoalLogMapper;
import com.noor.budget_ph.mapper.PriorityGoalMapper;
import com.noor.budget_ph.model.Income;
import com.noor.budget_ph.model.PriorityGoal;
import com.noor.budget_ph.model.PriorityGoalLog;
import com.noor.budget_ph.model.User;
import com.noor.budget_ph.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.InputMismatchException;
import java.util.List;

@Service
public class PriorityGoalService {
    @Autowired
    PriorityGoalRepository priorityGoalRepository;
    @Autowired
    PriorityGoalLogRepository priorityGoalLogRepository;
    @Autowired
    UserRepository userRepository;
    @Autowired
    PriorityGoalMapper priorityGoalMapper;
    @Autowired
    PriorityGoalLogMapper priorityGoalLogMapper;


    public List<PriorityGoalDTO> getPriorityGoalList(String name){
        return priorityGoalMapper.toDTOList(priorityGoalRepository.findByUserGoalUsername(name));
    }

    public List<PriorityGoalLogDTO> getPriorityGoalLogList(Long id, String name){
        if(priorityGoalLogRepository.existsByPriorityGoalLogIdAndPriorityGoalUserGoalUsername(id, name)){
            return priorityGoalLogMapper.toDTOList(priorityGoalLogRepository.findByPriorityGoalPriorityGoalId(id));
        }
        return null;
    }

    public void createPriorityGoal(PriorityGoal goal, String name){
        User user = userRepository.findByUsername(name);
        if(user == null){
            throw new NullPointerException("Username doesn't exist");
        }
        goal.setCreatedAt(LocalDateTime.now());
        goal.setUpdatedAt(LocalDateTime.now());
        goal.setUpdatedBy(name);
        goal.setCreatedBy(name);
        goal.setUserGoal(user);
        priorityGoalRepository.save(goal);
    }

    public void createPriorityGoalLog(PriorityGoalLog log, String name, Long id){
        PriorityGoal goal = priorityGoalRepository.findByUserGoalUsernameAndPriorityGoalId(name, id);
        if(goal == null){
            throw new NullPointerException("Goal or ID doesn't exist");
        }
        log.setCreatedAt(LocalDateTime.now());
        log.setUpdatedAt(LocalDateTime.now());
        log.setUpdatedBy(name);
        log.setCreatedBy(name);
        log.setPriorityGoal(goal);
        priorityGoalLogRepository.save(log);
    }
}
