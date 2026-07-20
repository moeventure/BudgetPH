package com.noor.budget_ph.restcontroller;

import com.noor.budget_ph.dto.deletedto.DeletePriorityGoalDTO;
import com.noor.budget_ph.dto.deletedto.DeletePriorityGoalLogDTO;
import com.noor.budget_ph.dto.responsedto.PriorityGoalDTO;
import com.noor.budget_ph.dto.responsedto.PriorityGoalLogDTO;
import com.noor.budget_ph.dto.createdto.NewPriorityGoalDTO;
import com.noor.budget_ph.dto.createdto.NewPriorityGoalLogDTO;
import com.noor.budget_ph.dto.updatedto.UpdatePriorityGoalDTO;
import com.noor.budget_ph.dto.updatedto.UpdatePriorityGoalLogDTO;
import com.noor.budget_ph.mapper.newmapper.NewPriorityGoalLogMapper;
import com.noor.budget_ph.mapper.newmapper.NewPriorityGoalMapper;
import com.noor.budget_ph.model.PriorityGoal;
import com.noor.budget_ph.model.PriorityGoalLog;
import com.noor.budget_ph.model.Response;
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

    @GetMapping("/getGoalList")
    public List<PriorityGoalDTO> getPriorityGoal(Authentication authentication){
        return priorityGoalService.getPriorityGoalList(authentication.getName());
    }

    @PostMapping("/addPriorityGoal")
    public ResponseEntity<Response> addPriorityGoal(@Valid @RequestBody NewPriorityGoalDTO newPriorityGoalDTO, Authentication authentication){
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

    @PutMapping("/updateGoal/{goalId}")
    public ResponseEntity<Response> updateGoal(@Valid @RequestBody UpdatePriorityGoalDTO updatePriorityGoalDTO, Authentication authentication, @PathVariable(name = "goalId") Long id){
        priorityGoalService.updateGoal(updatePriorityGoalDTO, authentication.getName(), id);
        Response response = new Response();
        response.setStatusCode("200");
        response.setStatusMsg("Goal updated successfully");
        return ResponseEntity
                .status(HttpStatus.OK)
                .header("isGoalUpdated", "true")
                .body(response);
    }

    @DeleteMapping("/{logId}/permanent")
    public ResponseEntity<Response> permanentDeleteGoal(Authentication authentication, @PathVariable(name = "logId") Long id){
        priorityGoalService.permanentDeleteLog(authentication.getName(), id);
        Response response = new Response();
        response.setStatusCode("200");
        response.setStatusMsg("Log deleted successfully");
        return ResponseEntity
                .status(HttpStatus.OK)
                .header("isLogDeleted", "true")
                .body(response);
    }

    @PutMapping("/{logId}/restore")
    public ResponseEntity<Response> restoreGoal(Authentication authentication, @PathVariable(name = "logId") Long id){
        priorityGoalService.restoreLog(authentication.getName(), id);
        Response response = new Response();
        response.setStatusCode("200");
        response.setStatusMsg("Goal restored successfully");
        return ResponseEntity
                .status(HttpStatus.OK)
                .header("isGoalRestored", "true")
                .body(response);
    }

    @PostMapping("/delete")
    public ResponseEntity<Response> deleteGoals(@Valid @RequestBody DeletePriorityGoalDTO deletePriorityGoalDTO, Authentication authentication){
        priorityGoalService.softDeleteLogs(authentication.getName(), deletePriorityGoalDTO);
        Response response = new Response();
        response.setStatusCode("200");
        response.setStatusMsg("Goal deleted successfully");
        return ResponseEntity
                .status(HttpStatus.OK)
                .header("isGoalDeleted", "true")
                .body(response);
    }

    @PostMapping("/permanent")
    public ResponseEntity<Response> permanentDeleteGoals(@Valid @RequestBody DeletePriorityGoalDTO deletePriorityGoalDTO, Authentication authentication){
        priorityGoalService.permanentDeleteLogs(authentication.getName(), deletePriorityGoalDTO);
        Response response = new Response();
        response.setStatusCode("200");
        response.setStatusMsg("Goal deleted successfully");
        return ResponseEntity
                .status(HttpStatus.OK)
                .header("isGoalDeleted", "true")
                .body(response);
    }

    @PostMapping("/restore")
    public ResponseEntity<Response> restoreDeleteGoals(@Valid @RequestBody DeletePriorityGoalDTO deletePriorityGoalDTO, Authentication authentication){
        priorityGoalService.restoreLogs(authentication.getName(), deletePriorityGoalDTO);
        Response response = new Response();
        response.setStatusCode("200");
        response.setStatusMsg("Priority Goal restored successfully");
        return ResponseEntity
                .status(HttpStatus.OK)
                .header("isGoalRestored", "true")
                .body(response);
    }
}
