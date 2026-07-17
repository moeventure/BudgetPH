package com.noor.budget_ph.restcontroller;

import com.noor.budget_ph.model.Debt;
import com.noor.budget_ph.model.DebtLog;
import com.noor.budget_ph.repository.DebtLogRepository;
import com.noor.budget_ph.repository.DebtRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping(path = "/api/debt",produces = {MediaType.APPLICATION_JSON_VALUE,MediaType.APPLICATION_XML_VALUE})
@CrossOrigin(origins="*")
public class DebtRestController {
    @Autowired
    DebtRepository debtRepository;

    @Autowired
    DebtLogRepository debtLogRepository;

    @GetMapping("/getDebtList")
    public List<Debt> getPriorityGoalByUsername(@RequestParam(name = "username")  String name){
        return debtRepository.findByUserDebtUsername(name);
    }

    @GetMapping("/getDebtLogs")
    public List<DebtLog> getPriorityGoalLogByUsername(@RequestParam(name = "id")  int id){
        return debtLogRepository.findByDebtDebtId(id);
    }
}
