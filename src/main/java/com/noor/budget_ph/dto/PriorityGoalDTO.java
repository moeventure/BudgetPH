package com.noor.budget_ph.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class PriorityGoalDTO {
    private Long priorityGoalId;
    private String name;
    private BigDecimal goalAmount;
    private int level;
}
