package com.noor.budget_ph.restcontroller;

import com.noor.budget_ph.dto.createdto.NewDebtLogDTO;
import com.noor.budget_ph.dto.deletedto.DeleteDebtLogDTO;
import com.noor.budget_ph.dto.responsedto.DebtLogDTO;
import com.noor.budget_ph.dto.updatedto.UpdateDebtLogDTO;
import com.noor.budget_ph.model.Response;
import com.noor.budget_ph.service.DebtLogService;
import com.noor.budget_ph.service.DebtService;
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
@RequestMapping(path = "/api/debt-log",produces = {MediaType.APPLICATION_JSON_VALUE,MediaType.APPLICATION_XML_VALUE})
@CrossOrigin(origins="*")
public class DebtLogController {
    @Autowired
    DebtLogService debtLogService;

    @GetMapping("/getDebtLogs")
    public List<DebtLogDTO> getDebtLogByID(@RequestParam(name = "id")  Long id, Authentication authentication){
        return debtLogService.getDebtLogList(id, authentication.getName());
    }

    //To fix if will use PathVariable for DebtId
    @PostMapping("/addDebtLog")
    public ResponseEntity<Response> addDebtLog(@Valid @RequestBody NewDebtLogDTO newDebtLogDTO, Authentication authentication){
        debtLogService.createDebtLog(newDebtLogDTO, authentication.getName(), newDebtLogDTO.getDebtId());
        Response response = new Response();
        response.setStatusCode("200");
        response.setStatusMsg("Debt Log saved successfully");
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .header("isDebtLogCreated", "true")
                .body(response);
    }

    @PutMapping("/{logId}/update")
    public ResponseEntity<Response> updateLog(@Valid @RequestBody UpdateDebtLogDTO updateDebtLogDTO, Authentication authentication, @PathVariable(name = "logId") Long id){
        debtLogService.updateDebtLog(updateDebtLogDTO, authentication.getName(), id);
        Response response = new Response();
        response.setStatusCode("200");
        response.setStatusMsg("Debt Log updated successfully");
        return ResponseEntity
                .status(HttpStatus.OK)
                .header("isLogUpdated", "true")
                .body(response);
    }

    @DeleteMapping("/{logId}")
    public ResponseEntity<Response> deleteLog(Authentication authentication, @PathVariable(name = "logId") Long id){
        debtLogService.softDeleteLog(authentication.getName(), id);
        Response response = new Response();
        response.setStatusCode("200");
        response.setStatusMsg("Log deleted successfully");
        return ResponseEntity
                .status(HttpStatus.OK)
                .header("isLogDeleted", "true")
                .body(response);
    }

    @DeleteMapping("/{logId}/permanent")
    public ResponseEntity<Response> permanentDeleteLog(Authentication authentication, @PathVariable(name = "logId") Long id){
        debtLogService.permanentDeleteLog(authentication.getName(), id);
        Response response = new Response();
        response.setStatusCode("200");
        response.setStatusMsg("Log deleted successfully");
        return ResponseEntity
                .status(HttpStatus.OK)
                .header("isLogDeleted", "true")
                .body(response);
    }

    @PutMapping("/{logId}/restore")
    public ResponseEntity<Response> restoreLog(Authentication authentication, @PathVariable(name = "logId") Long id){
        debtLogService.restoreLog(authentication.getName(), id);
        Response response = new Response();
        response.setStatusCode("200");
        response.setStatusMsg("Debt Log restored successfully");
        return ResponseEntity
                .status(HttpStatus.OK)
                .header("isLogRestored", "true")
                .body(response);
    }

    @PostMapping("/delete")
    public ResponseEntity<Response> deleteLogs(@Valid @RequestBody DeleteDebtLogDTO deleteDebtLogDTO, Authentication authentication){
        debtLogService.softDeleteLogs(authentication.getName(), deleteDebtLogDTO);
        Response response = new Response();
        response.setStatusCode("200");
        response.setStatusMsg("Debt logs deleted successfully");
        return ResponseEntity
                .status(HttpStatus.OK)
                .header("isDebtLogDeleted", "true")
                .body(response);
    }

    @PostMapping("/permanent")
    public ResponseEntity<Response> permanentDeleteLogs(@Valid @RequestBody DeleteDebtLogDTO deleteDebtLogDTO, Authentication authentication){
        debtLogService.permanentDeleteLogs(authentication.getName(), deleteDebtLogDTO);
        Response response = new Response();
        response.setStatusCode("200");
        response.setStatusMsg("Debt logs deleted successfully");
        return ResponseEntity
                .status(HttpStatus.OK)
                .header("isDebtLogDeleted", "true")
                .body(response);
    }

    @PostMapping("/restore")
    public ResponseEntity<Response> restoreDeleteLogs(@Valid @RequestBody DeleteDebtLogDTO deleteDebtLogDTO, Authentication authentication){
        debtLogService.restoreLogs(authentication.getName(), deleteDebtLogDTO);
        Response response = new Response();
        response.setStatusCode("200");
        response.setStatusMsg("Debt logs restored successfully");
        return ResponseEntity
                .status(HttpStatus.OK)
                .header("isDebtLogRestored", "true")
                .body(response);
    }

}
