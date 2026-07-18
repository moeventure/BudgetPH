package com.noor.budget_ph.restcontroller;

import com.noor.budget_ph.dto.ExpenseDTO;
import com.noor.budget_ph.mapper.ExpenseMapper;
import com.noor.budget_ph.model.Expense;
import com.noor.budget_ph.model.Response;
import com.noor.budget_ph.model.User;
import com.noor.budget_ph.repository.ExpenseRepository;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@RestController
@RequestMapping(path = "/api/expense",produces = {MediaType.APPLICATION_JSON_VALUE,MediaType.APPLICATION_XML_VALUE})
@CrossOrigin(origins="*")
public class ExpenseRestController {
    @Autowired
    ExpenseRepository expenseRepository;

    @Autowired
    ExpenseMapper expenseMapper;

    @GetMapping("/getExpenseList")
    //@ResponseBody
    public List<Expense> getExpenseListByUsername(Authentication authentication){
        return expenseRepository.findByUserExpenseUsername(authentication.getName());
    }

    @PostMapping("/addExpense")
    public ResponseEntity<Response> addExpense(@RequestHeader("invocationFrom") String invocationFrom,
                                               @Valid @RequestBody ExpenseDTO expenseDTO, Authentication authentication){
        log.info(String.format("Header invocationFrom = %s", invocationFrom));
        Expense expense = expenseMapper.toExpense(expenseDTO);
        expense.setCreatedAt(LocalDateTime.now());
        expense.setUpdatedAt(LocalDateTime.now());
        expense.setUpdatedBy(authentication.getName());
        expense.setCreatedBy(authentication.getName());
        expenseRepository.save(expense);
        Response response = new Response();
        response.setStatusCode("200");
        response.setStatusMsg("Expense saved successfully");
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .header("isExpenseCreated", "true")
                .body(response);
    }

}
