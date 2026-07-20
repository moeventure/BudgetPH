package com.noor.budget_ph.service;

import com.noor.budget_ph.dto.createdto.NewDebtLogDTO;
import com.noor.budget_ph.dto.deletedto.DeleteDebtLogDTO;
import com.noor.budget_ph.dto.responsedto.DebtLogDTO;
import com.noor.budget_ph.dto.updatedto.UpdateDebtLogDTO;
import com.noor.budget_ph.mapper.newmapper.NewDebtLogMapper;
import com.noor.budget_ph.mapper.newmapper.NewDebtMapper;
import com.noor.budget_ph.mapper.responsemapper.DebtLogMapper;
import com.noor.budget_ph.mapper.responsemapper.DebtMapper;
import com.noor.budget_ph.model.Debt;
import com.noor.budget_ph.model.DebtLog;
import com.noor.budget_ph.repository.DebtLogRepository;
import com.noor.budget_ph.repository.DebtRepository;
import com.noor.budget_ph.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class DebtLogService {
    @Autowired
    DebtRepository debtRepository;
    @Autowired
    DebtLogRepository debtLogRepository;
    @Autowired
    UserRepository userRepository;
    @Autowired
    DebtMapper debtMapper;
    @Autowired
    DebtLogMapper debtLogMapper;
    @Autowired
    NewDebtMapper newDebtMapper;
    @Autowired
    NewDebtLogMapper newDebtLogMapper;

    public List<DebtLogDTO> getDebtLogList(Long id, String name){
        if(debtLogRepository.existsByDebtLogIdAndDebtUserDebtUsername(id, name)){
            return debtLogMapper.toDTOList(debtLogRepository.findByDebtDebtIdAndLastDeletedIsNull(id));
        }
        return null;
    }

    public void createDebtLog(NewDebtLogDTO newDebtLogDTO, String name, Long id){
        DebtLog log = newDebtLogMapper.toDebtLog(newDebtLogDTO);
        Debt debt = debtRepository.findByUserDebtUsernameAndDebtIdAndLastDeletedIsNull(name, id).orElseThrow(() -> new RuntimeException("Debt does not exist"));
        log.setCreatedAt(LocalDateTime.now());
        log.setUpdatedAt(LocalDateTime.now());
        log.setUpdatedBy(name);
        log.setCreatedBy(name);
        log.setDebt(debt);
        debtLogRepository.save(log);
    }

    public void updateDebtLog(UpdateDebtLogDTO updateDebtLogDTO, String name, Long id){
        DebtLog log = debtLogRepository.findByDebtLogIdAndDebtUserDebtUsernameAndLastDeletedIsNull(id, name).orElseThrow(() -> new RuntimeException("Debt Log does not exist"));
        debtLogMapper.updateDebtLogFromDto(updateDebtLogDTO, log);
        log.setUpdatedAt(LocalDateTime.now());
        log.setUpdatedBy(name);
        debtLogRepository.save(log);
    }

    public void softDeleteLog(String name, Long id){
        DebtLog log = debtLogRepository.findByDebtLogIdAndDebtUserDebtUsername(id, name).orElseThrow(() -> new RuntimeException("Debt Log does not exist"));
        log.setLastDeleted(LocalDate.now());
        log.setUpdatedAt(LocalDateTime.now());
        log.setUpdatedBy(name);
        debtLogRepository.save(log);
    }

    public void permanentDeleteLog(String name, Long id){
        DebtLog log = debtLogRepository.findByDebtLogIdAndDebtUserDebtUsernameAndLastDeletedIsNotNull(id, name).orElseThrow(() -> new RuntimeException("Debt Log does not exist"));
        debtLogRepository.delete(log);
    }

    public void restoreLog(String name, Long id){
        DebtLog log = debtLogRepository.findByDebtLogIdAndDebtUserDebtUsernameAndLastDeletedIsNotNull(id, name).orElseThrow(() -> new RuntimeException("Debt Log does not exist"));
        log.setLastDeleted(null);
        log.setUpdatedAt(LocalDateTime.now());
        log.setUpdatedBy(name);
        debtLogRepository.save(log);
    }

    public void softDeleteLogs(String name, DeleteDebtLogDTO deleteDebtLogDTO){
        List<DebtLog> logs = null;
        for(Long id: deleteDebtLogDTO.getDebtLogIds()) {
            logs.add(debtLogRepository.findByDebtLogIdAndDebtUserDebtUsername(id, name).orElseThrow(() -> new RuntimeException("Debt Log does not exist")));
            logs.getLast().setLastDeleted(LocalDate.now());
            logs.getLast().setUpdatedAt(LocalDateTime.now());
            logs.getLast().setUpdatedBy(name);
        }
        if(logs == null){
            throw new RuntimeException("No logs were selected for deletion!");
        }
        debtLogRepository.saveAll(logs);
    }

    public void permanentDeleteLogs(String name, DeleteDebtLogDTO deleteDebtLogDTO){
        List<DebtLog> logs = null;
        for(Long id: deleteDebtLogDTO.getDebtLogIds()) {
            logs.add(debtLogRepository.findByDebtLogIdAndDebtUserDebtUsernameAndLastDeletedIsNotNull(id, name).orElseThrow(() -> new RuntimeException("Debt Log does not exist")));
        }
        if(logs == null){
            throw new RuntimeException("No logs were selected for deletion!");
        }
        debtLogRepository.deleteAll(logs);
    }

    public void restoreLogs(String name, DeleteDebtLogDTO deleteDebtLogDTO){
        List<DebtLog> logs = null;
        for(Long id: deleteDebtLogDTO.getDebtLogIds()) {
            logs.add(debtLogRepository.findByDebtLogIdAndDebtUserDebtUsernameAndLastDeletedIsNotNull(id, name).orElseThrow(() -> new RuntimeException("Debt Log does not exist")));
            logs.getLast().setLastDeleted(null);
            logs.getLast().setUpdatedAt(LocalDateTime.now());
            logs.getLast().setUpdatedBy(name);
        }
        if(logs == null){
            throw new RuntimeException("No logs were selected for restoration!");
        }
        debtLogRepository.saveAll(logs);
    }
}
