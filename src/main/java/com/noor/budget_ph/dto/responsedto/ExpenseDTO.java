package com.noor.budget_ph.dto.responsedto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class ExpenseDTO {
    private Long expenseId;
    private String type;
    private BigDecimal amount;
    private Long categoryId;
    private LocalDate date;
}
