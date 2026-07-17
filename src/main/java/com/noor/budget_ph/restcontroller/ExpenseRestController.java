package com.noor.budget_ph.restcontroller;

import com.noor.budget_ph.model.Expense;
import com.noor.budget_ph.repository.ExpenseRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping(path = "/api/expense",produces = {MediaType.APPLICATION_JSON_VALUE,MediaType.APPLICATION_XML_VALUE})
@CrossOrigin(origins="*")
public class ExpenseRestController {
    @Autowired
    ExpenseRepository expenseRepository;

    @GetMapping("/getExpenseList")
    //@ResponseBody
    public List<Expense> getExpenseListByUsername(@RequestParam(name = "username")  String name){
        return expenseRepository.findByUserExpenseUsername(name);
    }

}
