package com.noor.budget_ph.restcontroller;

import com.noor.budget_ph.dto.PriorityGoalDTO;
import com.noor.budget_ph.dto.PriorityGoalLogDTO;
import com.noor.budget_ph.dto_new.NewIncomeDTO;
import com.noor.budget_ph.dto_new.NewPriorityGoalDTO;
import com.noor.budget_ph.dto_new.NewPriorityGoalLogDTO;
import com.noor.budget_ph.mapper.PriorityGoalLogMapper;
import com.noor.budget_ph.mapper.PriorityGoalMapper;
import com.noor.budget_ph.mapper_new.NewPriorityGoalLogMapper;
import com.noor.budget_ph.mapper_new.NewPriorityGoalMapper;
import com.noor.budget_ph.model.Income;
import com.noor.budget_ph.model.PriorityGoal;
import com.noor.budget_ph.model.PriorityGoalLog;
import com.noor.budget_ph.model.Response;
import com.noor.budget_ph.repository.PriorityGoalLogRepository;
import com.noor.budget_ph.repository.PriorityGoalRepository;
import com.noor.budget_ph.service.PriorityGoalService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping(path = "/api/goal",produces = {MediaType.APPLICATION_JSON_VALUE,MediaType.APPLICATION_XML_VALUE})
@CrossOrigin(origins="*")
public class PriorityGoalRestController {
    @Autowired
    PriorityGoalService priorityGoalService;
    @Autowired
    NewPriorityGoalMapper newPriorityGoalMapper;
    @Autowired
    NewPriorityGoalLogMapper newPriorityGoalLogMapper;

    @GetMapping("/getGoalList")
    public List<PriorityGoalDTO> getPriorityGoalByUsername(Authentication authentication){
        return priorityGoalService.getPriorityGoalList(authentication.getName());
    }

    @GetMapping("/getGoalLogs")
    public List<PriorityGoalLogDTO> getPriorityGoalLogByID(@RequestParam(name = "id")  Long id, Authentication authentication){
        return priorityGoalService.getPriorityGoalLogList(id, authentication.getName());
    }

    @PostMapping("/addPriorityGoal")
    public ResponseEntity<Response> addPriorityGoal(@RequestHeader("invocationFrom") String invocationFrom,
                                                    @Valid @RequestBody NewPriorityGoalDTO newPriorityGoalDTO, Authentication authentication){
        log.info(String.format("Header invocationFrom = %s", invocationFrom));
        PriorityGoal log = newPriorityGoalMapper.toPriorityGoal(newPriorityGoalDTO);
        priorityGoalService.createPriorityGoal(log, authentication.getName());
        Response response = new Response();
        response.setStatusCode("200");
        response.setStatusMsg("Priority Goal saved successfully");
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .header("isPriorityGoalCreated", "true")
                .body(response);
    }

    @PostMapping("/addPriorityGoalLog")
    public ResponseEntity<Response> addPriorityGoalLog(@RequestHeader("invocationFrom") String invocationFrom,
                                                       @Valid @RequestBody NewPriorityGoalLogDTO newPriorityGoalLogDTO, Authentication authentication){
        log.info(String.format("Header invocationFrom = %s", invocationFrom));
        PriorityGoalLog log = newPriorityGoalLogMapper.toPriorityGoalLog(newPriorityGoalLogDTO);
        priorityGoalService.createPriorityGoalLog(log, authentication.getName(), newPriorityGoalLogDTO.getGoalId());
        Response response = new Response();
        response.setStatusCode("200");
        response.setStatusMsg("Priority Goal Log saved successfully");
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .header("isPriorityGoalLogCreated", "true")
                .body(response);
    }
}
