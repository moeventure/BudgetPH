package com.noor.budget_ph.dto.responsedto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class PriorityGoalDTO {
    private Long priorityGoalId;
    private String name;
    private BigDecimal goalAmount;
    private int level;
    private LocalDate date;
}
