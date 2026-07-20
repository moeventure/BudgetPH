package com.noor.budget_ph.restcontroller;

import com.noor.budget_ph.dto.createdto.NewDebtDTO;
import com.noor.budget_ph.dto.createdto.NewDebtLogDTO;
import com.noor.budget_ph.dto.deletedto.DeleteDebtDTO;
import com.noor.budget_ph.dto.deletedto.DeleteDebtLogDTO;
import com.noor.budget_ph.dto.responsedto.DebtDTO;
import com.noor.budget_ph.dto.responsedto.DebtLogDTO;
import com.noor.budget_ph.dto.updatedto.UpdateDebtDTO;
import com.noor.budget_ph.dto.updatedto.UpdateDebtLogDTO;
import com.noor.budget_ph.model.*;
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
@RequestMapping(path = "/api/debt",produces = {MediaType.APPLICATION_JSON_VALUE,MediaType.APPLICATION_XML_VALUE})
@CrossOrigin(origins="*")
public class DebtRestController {
    @Autowired
    DebtService debtService;

    @GetMapping("/getDebtList")
    public List<DebtDTO> getDebtList(Authentication authentication){
        return debtService.getDebtList(authentication.getName());
    }

    @PostMapping("/addDebt")
    public ResponseEntity<Response> addDebt(@Valid @RequestBody NewDebtDTO newDebtDTO, Authentication authentication){
        debtService.createDebt(newDebtDTO, authentication.getName());
        Response response = new Response();
        response.setStatusCode("200");
        response.setStatusMsg("Debt saved successfully");
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .header("isDebtCreated", "true")
                .body(response);
    }

    @PutMapping("/updateDebt/{debtId}")
    public ResponseEntity<Response> updateGoal(@Valid @RequestBody UpdateDebtDTO updateDebtDTO, Authentication authentication, @PathVariable(name = "debtId") Long id){
        debtService.updateDebt(updateDebtDTO, authentication.getName(), id);
        Response response = new Response();
        response.setStatusCode("200");
        response.setStatusMsg("Debt updated successfully");
        return ResponseEntity
                .status(HttpStatus.OK)
                .header("isDebtUpdated", "true")
                .body(response);
    }

    @DeleteMapping("/{debtId}")
    public ResponseEntity<Response> deleteDebt(Authentication authentication, @PathVariable(name = "debtId") Long id){
        debtService.softDeleteDebt(authentication.getName(), id);
        Response response = new Response();
        response.setStatusCode("200");
        response.setStatusMsg("Debt deleted successfully");
        return ResponseEntity
                .status(HttpStatus.OK)
                .header("isDebtDeleted", "true")
                .body(response);
    }

    @DeleteMapping("/{debtId}/permanent")
    public ResponseEntity<Response> permanentDeleteLog(Authentication authentication, @PathVariable(name = "debtId") Long id){
        debtService.permanentDeleteDebt(authentication.getName(), id);
        Response response = new Response();
        response.setStatusCode("200");
        response.setStatusMsg("Debt deleted successfully");
        return ResponseEntity
                .status(HttpStatus.OK)
                .header("isDebtDeleted", "true")
                .body(response);
    }

    @PostMapping("/{debtId}/restore")
    public ResponseEntity<Response> restoreLog(Authentication authentication, @PathVariable(name = "debtId") Long id){
        debtService.restoreDebt(authentication.getName(), id);
        Response response = new Response();
        response.setStatusCode("200");
        response.setStatusMsg("Debt restored successfully");
        return ResponseEntity
                .status(HttpStatus.OK)
                .header("isDebtRestored", "true")
                .body(response);
    }

    @PostMapping("/delete")
    public ResponseEntity<Response> deleteDebts(@Valid @RequestBody DeleteDebtDTO deleteDebtDTO, Authentication authentication){
        debtService.softDeleteDebts(authentication.getName(), deleteDebtDTO);
        Response response = new Response();
        response.setStatusCode("200");
        response.setStatusMsg("Debts deleted successfully");
        return ResponseEntity
                .status(HttpStatus.OK)
                .header("isDebtDeleted", "true")
                .body(response);
    }

    @PostMapping("/permanent")
    public ResponseEntity<Response> permanentDeleteDebtss(@Valid @RequestBody DeleteDebtDTO deleteDebtDTO, Authentication authentication){
        debtService.permanentDeleteDebts(authentication.getName(), deleteDebtDTO);
        Response response = new Response();
        response.setStatusCode("200");
        response.setStatusMsg("Debts deleted successfully");
        return ResponseEntity
                .status(HttpStatus.OK)
                .header("isDebtDeleted", "true")
                .body(response);
    }

    @PostMapping("/restore")
    public ResponseEntity<Response> restoreDeleteDebts(@Valid @RequestBody DeleteDebtDTO deleteDebtDTO, Authentication authentication){
        debtService.restoreDebts(authentication.getName(), deleteDebtDTO);
        Response response = new Response();
        response.setStatusCode("200");
        response.setStatusMsg("Debts restored successfully");
        return ResponseEntity
                .status(HttpStatus.OK)
                .header("isDebtRestored", "true")
                .body(response);
    }

}
