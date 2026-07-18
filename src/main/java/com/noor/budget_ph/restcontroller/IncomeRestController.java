package com.noor.budget_ph.restcontroller;

import com.noor.budget_ph.model.Income;
import com.noor.budget_ph.repository.IncomeRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping(path = "/api/income",produces = {MediaType.APPLICATION_JSON_VALUE,MediaType.APPLICATION_XML_VALUE})
@CrossOrigin(origins="*")
public class IncomeRestController {
    @Autowired
    IncomeRepository incomeRepository;

    @GetMapping("/getIncomeList")
    //@ResponseBody
    public List<Income> getIncomeListByUsername(Authentication authentication){
        return incomeRepository.findByUserIncomeUsername(authentication.getName());
    }
}
