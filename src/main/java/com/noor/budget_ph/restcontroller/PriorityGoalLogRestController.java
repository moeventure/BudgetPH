package com.noor.budget_ph.restcontroller;

import com.noor.budget_ph.dto.createdto.NewPriorityGoalLogDTO;
import com.noor.budget_ph.dto.deletedto.DeletePriorityGoalLogDTO;
import com.noor.budget_ph.dto.responsedto.PriorityGoalLogDTO;
import com.noor.budget_ph.dto.updatedto.UpdatePriorityGoalLogDTO;
import com.noor.budget_ph.mapper.newmapper.NewPriorityGoalLogMapper;
import com.noor.budget_ph.model.PriorityGoalLog;
import com.noor.budget_ph.model.Response;
import com.noor.budget_ph.service.PriorityGoalLogService;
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
@RequestMapping(path = "/api/goal-log",produces = {MediaType.APPLICATION_JSON_VALUE,MediaType.APPLICATION_XML_VALUE})
@CrossOrigin(origins="*")
public class PriorityGoalLogRestController {
    @Autowired
    PriorityGoalLogService priorityGoalLogService;
    @Autowired
    NewPriorityGoalLogMapper newPriorityGoalLogMapper;

    @GetMapping("/getGoalLogs")
    public List<PriorityGoalLogDTO> getPriorityGoalLogByID(@RequestParam(name = "id")  Long id, Authentication authentication){
        return priorityGoalLogService.getPriorityGoalLogList(id, authentication.getName());
    }

    @PostMapping("/addPriorityGoalLog")
    public ResponseEntity<Response> addPriorityGoalLog(@Valid @RequestBody NewPriorityGoalLogDTO newPriorityGoalLogDTO, Authentication authentication){
        PriorityGoalLog log = newPriorityGoalLogMapper.toPriorityGoalLog(newPriorityGoalLogDTO);
        priorityGoalLogService.createPriorityGoalLog(log, authentication.getName(), newPriorityGoalLogDTO.getGoalId());
        Response response = new Response();
        response.setStatusCode("200");
        response.setStatusMsg("Priority Goal Log saved successfully");
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .header("isPriorityGoalLogCreated", "true")
                .body(response);
    }

    @PutMapping("/updateGoalLog/{logId}")
    public ResponseEntity<Response> updateLog(@Valid @RequestBody UpdatePriorityGoalLogDTO updatePriorityGoalLogDTO, Authentication authentication, @PathVariable(name = "logId") Long id){
        priorityGoalLogService.updateGoalLog(updatePriorityGoalLogDTO, authentication.getName(), id);
        Response response = new Response();
        response.setStatusCode("200");
        response.setStatusMsg("Goal Log updated successfully");
        return ResponseEntity
                .status(HttpStatus.OK)
                .header("isLogUpdated", "true")
                .body(response);
    }

    @DeleteMapping("/{logId}/permanent")
    public ResponseEntity<Response> permanentDeleteLog(Authentication authentication, @PathVariable(name = "logId") Long id){
        priorityGoalLogService.permanentDeleteLog(authentication.getName(), id);
        Response response = new Response();
        response.setStatusCode("200");
        response.setStatusMsg("Goal Log deleted successfully");
        return ResponseEntity
                .status(HttpStatus.OK)
                .header("isGoalLogDeleted", "true")
                .body(response);
    }

    @PutMapping("/{logId}/restore")
    public ResponseEntity<Response> restoreLog(Authentication authentication, @PathVariable(name = "logId") Long id){
        priorityGoalLogService.restoreLog(authentication.getName(), id);
        Response response = new Response();
        response.setStatusCode("200");
        response.setStatusMsg("Goal Log restored successfully");
        return ResponseEntity
                .status(HttpStatus.OK)
                .header("isGoalLogRestored", "true")
                .body(response);
    }

    @PostMapping("/delete")
    public ResponseEntity<Response> deleteLogs(@Valid @RequestBody DeletePriorityGoalLogDTO deletePriorityGoalLogDTO, Authentication authentication){
        priorityGoalLogService.softDeleteLogs(authentication.getName(), deletePriorityGoalLogDTO);
        Response response = new Response();
        response.setStatusCode("200");
        response.setStatusMsg("Goal logs deleted successfully");
        return ResponseEntity
                .status(HttpStatus.OK)
                .header("isGoalLogDeleted", "true")
                .body(response);
    }

    @PostMapping("/permanent")
    public ResponseEntity<Response> permanentDeleteLogs(@Valid @RequestBody DeletePriorityGoalLogDTO deletePriorityGoalLogDTO, Authentication authentication){
        priorityGoalLogService.permanentDeleteLogs(authentication.getName(), deletePriorityGoalLogDTO);
        Response response = new Response();
        response.setStatusCode("200");
        response.setStatusMsg("Goal logs deleted successfully");
        return ResponseEntity
                .status(HttpStatus.OK)
                .header("isGoalLogDeleted", "true")
                .body(response);
    }

    @PostMapping("/restore")
    public ResponseEntity<Response> restoreDeleteLogs(@Valid @RequestBody DeletePriorityGoalLogDTO deletePriorityGoalLogDTO, Authentication authentication){
        priorityGoalLogService.restoreLogs(authentication.getName(), deletePriorityGoalLogDTO);
        Response response = new Response();
        response.setStatusCode("200");
        response.setStatusMsg("Priority Goal logs restored successfully");
        return ResponseEntity
                .status(HttpStatus.OK)
                .header("isGoalLogRestored", "true")
                .body(response);
    }
}
