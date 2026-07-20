package com.noor.budget_ph.service;

import com.noor.budget_ph.dto.createdto.NewDebtDTO;
import com.noor.budget_ph.dto.createdto.NewDebtLogDTO;
import com.noor.budget_ph.dto.deletedto.DeleteDebtDTO;
import com.noor.budget_ph.dto.deletedto.DeleteDebtLogDTO;
import com.noor.budget_ph.dto.responsedto.DebtDTO;
import com.noor.budget_ph.dto.responsedto.DebtLogDTO;
import com.noor.budget_ph.dto.updatedto.UpdateDebtDTO;
import com.noor.budget_ph.dto.updatedto.UpdateDebtLogDTO;
import com.noor.budget_ph.mapper.newmapper.NewDebtLogMapper;
import com.noor.budget_ph.mapper.newmapper.NewDebtMapper;
import com.noor.budget_ph.mapper.responsemapper.DebtLogMapper;
import com.noor.budget_ph.mapper.responsemapper.DebtMapper;
import com.noor.budget_ph.model.*;
import com.noor.budget_ph.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class DebtService {
    @Autowired
    DebtRepository debtRepository;
    @Autowired
    UserRepository userRepository;
    @Autowired
    DebtMapper debtMapper;
    @Autowired
    NewDebtMapper newDebtMapper;

    public List<DebtDTO> getDebtList(String name){
        return debtMapper.toDTOList(debtRepository.findByUserDebtUsernameAndLastDeletedIsNull(name));
    }

    public void createDebt(NewDebtDTO newDebtDTO, String name){
        Debt debt = newDebtMapper.toDebt(newDebtDTO);
        User user = userRepository.findByUsername(name);
        if(user == null){
            throw new RuntimeException("Username doesn't exist");
        }
        debt.setCreatedAt(LocalDateTime.now());
        debt.setUpdatedAt(LocalDateTime.now());
        debt.setUpdatedBy(name);
        debt.setCreatedBy(name);
        debt.setUserDebt(user);
        debtRepository.save(debt);
    }

    public void updateDebt(UpdateDebtDTO updateDebtDTO, String name, Long id){
        Debt debt = debtRepository.findByUserDebtUsernameAndDebtIdAndLastDeletedIsNull(name, id).orElseThrow(() -> new RuntimeException("Debt does not exist"));
        debtMapper.updateDebtFromDto(updateDebtDTO, debt);
        debt.setUpdatedAt(LocalDateTime.now());
        debt.setUpdatedBy(name);
        debtRepository.save(debt);
    }

    public void softDeleteDebt(String name, Long id){
        Debt debt = debtRepository.findByUserDebtUsernameAndDebtId(name, id).orElseThrow(() -> new RuntimeException("Debt does not exist"));
        debt.setLastDeleted(LocalDate.now());
        debt.setUpdatedAt(LocalDateTime.now());
        debt.setUpdatedBy(name);
        debtRepository.save(debt);
    }

    public void permanentDeleteDebt(String name, Long id){
        Debt debt = debtRepository.findByUserDebtUsernameAndDebtIdAndLastDeletedIsNotNull(name, id).orElseThrow(() -> new RuntimeException("Debt does not exist"));
        debtRepository.delete(debt);
    }

    public void restoreDebt(String name, Long id){
        Debt debt = debtRepository.findByUserDebtUsernameAndDebtIdAndLastDeletedIsNotNull(name, id).orElseThrow(() -> new RuntimeException("Debt does not exist"));
        debt.setLastDeleted(null);
        debt.setUpdatedAt(LocalDateTime.now());
        debt.setUpdatedBy(name);
        debtRepository.save(debt);
    }

    public void softDeleteDebts(String name, DeleteDebtDTO deleteDebtDTO){
        List<Debt> debts = null;
        for(Long id: deleteDebtDTO.getDebtIds()){
            debts.add(debtRepository.findByUserDebtUsernameAndDebtIdAndLastDeletedIsNotNull(name, id).orElseThrow(() -> new RuntimeException("Debt does not exist")));
            debts.getLast().setLastDeleted(LocalDate.now());
            debts.getLast().setUpdatedAt(LocalDateTime.now());
            debts.getLast().setUpdatedBy(name);
        }
        debtRepository.saveAll(debts);
    }

    public void permanentDeleteDebts(String name, DeleteDebtDTO deleteDebtDTO){
        List<Debt> debts = null;
        for(Long id: deleteDebtDTO.getDebtIds()){
            debts.add(debtRepository.findByUserDebtUsernameAndDebtIdAndLastDeletedIsNotNull(name, id).orElseThrow(() -> new RuntimeException("Debt does not exist")));
        }
        if (debts == null) {
            throw new RuntimeException("No debts were selected for deletion!");
        }
        debtRepository.deleteAll(debts);
    }

    public void restoreDebts(String name, DeleteDebtDTO deleteDebtDTO){
        List<Debt> debts = null;
        for(Long id: deleteDebtDTO.getDebtIds()) {
            debts.add(debtRepository.findByUserDebtUsernameAndDebtIdAndLastDeletedIsNotNull(name, id).orElseThrow(() -> new RuntimeException("Debt does not exist")));
            debts.getLast().setLastDeleted(null);
            debts.getLast().setUpdatedAt(LocalDateTime.now());
            debts.getLast().setUpdatedBy(name);
        }
        if(debts == null){
            throw new RuntimeException("No debts were selected for restoration!");
        }
        debtRepository.saveAll(debts);
    }
}
