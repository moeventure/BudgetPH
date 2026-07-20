package com.noor.budget_ph.service;

import com.noor.budget_ph.dto.deletedto.DeletePriorityGoalLogDTO;
import com.noor.budget_ph.dto.responsedto.PriorityGoalLogDTO;
import com.noor.budget_ph.dto.updatedto.UpdatePriorityGoalLogDTO;
import com.noor.budget_ph.mapper.responsemapper.PriorityGoalLogMapper;
import com.noor.budget_ph.mapper.responsemapper.PriorityGoalMapper;
import com.noor.budget_ph.model.PriorityGoal;
import com.noor.budget_ph.model.PriorityGoalLog;
import com.noor.budget_ph.repository.PriorityGoalLogRepository;
import com.noor.budget_ph.repository.PriorityGoalRepository;
import com.noor.budget_ph.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class PriorityGoalLogService {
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

    public List<PriorityGoalLogDTO> getPriorityGoalLogList(Long id, String name){
        if(priorityGoalLogRepository.existsByPriorityGoalLogIdAndPriorityGoalUserGoalUsername(id, name)){
            return priorityGoalLogMapper.toDTOList(priorityGoalLogRepository.findByPriorityGoalPriorityGoalId(id));
        }
        return null;
    }

    public void createPriorityGoalLog(PriorityGoalLog log, String name, Long id){
        PriorityGoal goal = priorityGoalRepository.findByUserGoalUsernameAndPriorityGoalIdAndLastDeletedIsNotNull(name, id).orElseThrow(() -> new RuntimeException("Goal log does not exist"));
        log.setCreatedAt(LocalDateTime.now());
        log.setUpdatedAt(LocalDateTime.now());
        log.setUpdatedBy(name);
        log.setCreatedBy(name);
        log.setPriorityGoal(goal);
        priorityGoalLogRepository.save(log);
    }

    public void updateGoalLog(UpdatePriorityGoalLogDTO updatePriorityGoalLogDTO, String name, Long id){
        PriorityGoalLog log = priorityGoalLogRepository.findByPriorityGoalLogIdAndPriorityGoalUserGoalUsernameAndLastDeletedIsNull(id, name).orElseThrow(() -> new RuntimeException("Goal log does not exist"));
        priorityGoalLogMapper.updateGoalLogFromDto(updatePriorityGoalLogDTO, log);
        log.setUpdatedAt(LocalDateTime.now());
        log.setUpdatedBy(name);
        priorityGoalLogRepository.save(log);
    }

    public void softDeleteLog(String name, Long id){
        PriorityGoalLog log = priorityGoalLogRepository.findByPriorityGoalLogIdAndPriorityGoalUserGoalUsername(id, name).orElseThrow(() -> new RuntimeException("Priority Goal log does not exist"));
        log.setLastDeleted(LocalDate.now());
        log.setUpdatedAt(LocalDateTime.now());
        log.setUpdatedBy(name);
        priorityGoalLogRepository.save(log);
    }

    public void permanentDeleteLog(String name, Long id){
        PriorityGoalLog log = priorityGoalLogRepository.findByPriorityGoalLogIdAndPriorityGoalUserGoalUsernameAndLastDeletedIsNotNull(id, name).orElseThrow(() -> new RuntimeException("Debt Log does not exist"));
        priorityGoalLogRepository.delete(log);
    }

    public void restoreLog(String name, Long id){
        PriorityGoalLog log = priorityGoalLogRepository.findByPriorityGoalLogIdAndPriorityGoalUserGoalUsernameAndLastDeletedIsNotNull(id, name).orElseThrow(() -> new RuntimeException("Debt Log does not exist"));
        log.setLastDeleted(null);
        log.setUpdatedAt(LocalDateTime.now());
        log.setUpdatedBy(name);
        priorityGoalLogRepository.save(log);
    }

    public void softDeleteLogs(String name, DeletePriorityGoalLogDTO deletePriorityGoalLogDTO){
        List<PriorityGoalLog> logs = null;
        for(Long id: deletePriorityGoalLogDTO.getGoalLogIds()) {
            logs.add(priorityGoalLogRepository.findByPriorityGoalLogIdAndPriorityGoalUserGoalUsername(id, name).orElseThrow(() -> new RuntimeException("Debt Log does not exist")));
            logs.getLast().setLastDeleted(LocalDate.now());
            logs.getLast().setUpdatedAt(LocalDateTime.now());
            logs.getLast().setUpdatedBy(name);
        }
        if(logs == null){
            throw new RuntimeException("No logs were selected for deletion!");
        }
        priorityGoalLogRepository.saveAll(logs);
    }

    public void permanentDeleteLogs(String name, DeletePriorityGoalLogDTO deletePriorityGoalLogDTO){
        List<PriorityGoalLog> logs = null;
        for(Long id: deletePriorityGoalLogDTO.getGoalLogIds()) {
            logs.add(priorityGoalLogRepository.findByPriorityGoalLogIdAndPriorityGoalUserGoalUsernameAndLastDeletedIsNotNull(id, name).orElseThrow(() -> new RuntimeException("Debt Log does not exist")));
        }
        if(logs == null){
            throw new RuntimeException("No logs were selected for deletion!");
        }
        priorityGoalLogRepository.deleteAll(logs);
    }

    public void restoreLogs(String name, DeletePriorityGoalLogDTO deletePriorityGoalLogDTO){
        List<PriorityGoalLog> logs = null;
        for(Long id: deletePriorityGoalLogDTO.getGoalLogIds()) {
            logs.add(priorityGoalLogRepository.findByPriorityGoalLogIdAndPriorityGoalUserGoalUsernameAndLastDeletedIsNotNull(id, name).orElseThrow(() -> new RuntimeException("Debt Log does not exist")));
            logs.getLast().setLastDeleted(null);
            logs.getLast().setUpdatedAt(LocalDateTime.now());
            logs.getLast().setUpdatedBy(name);
        }
        if(logs == null){
            throw new RuntimeException("No logs were selected for restoration!");
        }
        priorityGoalLogRepository.saveAll(logs);
    }
}
