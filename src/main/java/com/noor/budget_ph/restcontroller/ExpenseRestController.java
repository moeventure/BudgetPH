package com.noor.budget_ph.restcontroller;

import com.noor.budget_ph.dto.responsedto.ExpenseDTO;
import com.noor.budget_ph.dto.createdto.NewExpenseDTO;
import com.noor.budget_ph.dto.updatedto.UpdateExpenseDTO;
import com.noor.budget_ph.mapper.newmapper.NewExpenseMapper;
import com.noor.budget_ph.model.Expense;
import com.noor.budget_ph.model.Response;
import com.noor.budget_ph.service.ExpenseService;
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
@RequestMapping(path = "/api/expense",produces = {MediaType.APPLICATION_JSON_VALUE,MediaType.APPLICATION_XML_VALUE})
@CrossOrigin(origins="*")
public class ExpenseRestController {
    @Autowired
    ExpenseService  expenseService;
    @Autowired
    NewExpenseMapper newExpenseMapper;

    @GetMapping("/getExpenseList")
    public List<ExpenseDTO> getExpenseList(Authentication authentication){
        return expenseService.getExpenseList(authentication.getName());
    }

    @PostMapping("/addExpense")
    public ResponseEntity<Response> addExpense(@RequestHeader("invocationFrom") String invocationFrom,
                                               @Valid @RequestBody NewExpenseDTO newExpenseDTO, Authentication authentication){
        log.info(String.format("Header invocationFrom = %s", invocationFrom));
        Expense expense = newExpenseMapper.toExpense(newExpenseDTO);
        expenseService.createExpense(expense, authentication.getName());
        Response response = new Response();
        response.setStatusCode("200");
        response.setStatusMsg("Expense saved successfully");
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .header("isExpenseCreated", "true")
                .body(response);
    }

    @PutMapping("/updateExpense/{expenseId}")
    public ResponseEntity<Response> updateExpense(@RequestHeader("invocationFrom") String invocationFrom,
                                                 @Valid @RequestBody UpdateExpenseDTO updateExpenseDTO, Authentication authentication, @PathVariable(name = "expenseId") Long id){
        log.info(String.format("Header invocationFrom = %s", invocationFrom));
        expenseService.updateExpense(updateExpenseDTO, authentication.getName(), id);
        Response response = new Response();
        response.setStatusCode("200");
        response.setStatusMsg("Expense updated successfully");
        return ResponseEntity
                .status(HttpStatus.OK)
                .header("isExpenseUpdated", "true")
                .body(response);
    }

}
