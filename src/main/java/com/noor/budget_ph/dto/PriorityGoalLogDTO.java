package com.noor.budget_ph.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class PriorityGoalLogDTO {
    private double paidAmount;
    private LocalDate date;
}
