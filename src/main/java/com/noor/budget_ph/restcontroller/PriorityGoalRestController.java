package com.noor.budget_ph.restcontroller;

import com.noor.budget_ph.model.PriorityGoal;
import com.noor.budget_ph.model.PriorityGoalLog;
import com.noor.budget_ph.repository.PriorityGoalLogRepository;
import com.noor.budget_ph.repository.PriorityGoalRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping(path = "/api/goal",produces = {MediaType.APPLICATION_JSON_VALUE,MediaType.APPLICATION_XML_VALUE})
@CrossOrigin(origins="*")
public class PriorityGoalRestController {

    @Autowired
    PriorityGoalRepository priorityGoalRepository;

    @Autowired
    PriorityGoalLogRepository priorityGoalLogRepository;

    @GetMapping("/getGoalList")
    public List<PriorityGoal> getPriorityGoalByUsername(Authentication authentication){
        return priorityGoalRepository.findByUserGoalUsername(authentication.getName());
    }

    @GetMapping("/getGoalLogs")
    public List<PriorityGoalLog> getPriorityGoalLogByUsername(@RequestParam(name = "id")  int id){
        return priorityGoalLogRepository.findByPriorityGoalPriorityGoalId(id);
    }
}
