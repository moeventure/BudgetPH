package com.noor.budget_ph.restcontroller;

import com.noor.budget_ph.dto.responsedto.IncomeDTO;
import com.noor.budget_ph.dto.createdto.NewIncomeDTO;
import com.noor.budget_ph.dto.updatedto.UpdateIncomeDTO;
import com.noor.budget_ph.mapper.newmapper.NewIncomeMapper;
import com.noor.budget_ph.model.Income;
import com.noor.budget_ph.model.Response;
import com.noor.budget_ph.service.IncomeService;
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
@RequestMapping(path = "/api/income",produces = {MediaType.APPLICATION_JSON_VALUE,MediaType.APPLICATION_XML_VALUE})
@CrossOrigin(origins="*")
public class IncomeRestController {
    @Autowired
    IncomeService incomeService;
    @Autowired
    NewIncomeMapper newIncomeMapper;

    @GetMapping("/getIncomeList")
    public List<IncomeDTO> getIncomeList(Authentication authentication){
        return incomeService.getIncomeList(authentication.getName());
    }

    @PostMapping("/addIncome")
    public ResponseEntity<Response> addIncome(@RequestHeader("invocationFrom") String invocationFrom,
                                               @Valid @RequestBody NewIncomeDTO newIncomeDTO, Authentication authentication){
        log.info(String.format("Header invocationFrom = %s", invocationFrom));
        Income income = newIncomeMapper.toIncome(newIncomeDTO);
        incomeService.createIncome(income, authentication.getName());
        Response response = new Response();
        response.setStatusCode("200");
        response.setStatusMsg("Income saved successfully");
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .header("isIncomeCreated", "true")
                .body(response);
    }

    @PutMapping("/updateIncome/{incomeId}")
    public ResponseEntity<Response> updateIncome(@RequestHeader("invocationFrom") String invocationFrom,
                                                 @Valid @RequestBody UpdateIncomeDTO updateIncomeDTO, Authentication authentication, @PathVariable(name = "incomeId") Long id){
        log.info(String.format("Header invocationFrom = %s", invocationFrom));
        incomeService.updateIncome(updateIncomeDTO, authentication.getName(), id);
        Response response = new Response();
        response.setStatusCode("200");
        response.setStatusMsg("Income updated successfully");
        return ResponseEntity
                .status(HttpStatus.OK)
                .header("isIncomeUpdated", "true")
                .body(response);
    }
}
