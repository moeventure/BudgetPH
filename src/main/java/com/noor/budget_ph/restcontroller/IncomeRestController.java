package com.noor.budget_ph.restcontroller;

import com.noor.budget_ph.dto.IncomeDTO;
import com.noor.budget_ph.dto_new.NewExpenseDTO;
import com.noor.budget_ph.dto_new.NewIncomeDTO;
import com.noor.budget_ph.mapper_new.NewIncomeMapper;
import com.noor.budget_ph.model.Expense;
import com.noor.budget_ph.model.Income;
import com.noor.budget_ph.model.Response;
import com.noor.budget_ph.repository.IncomeRepository;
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
}
