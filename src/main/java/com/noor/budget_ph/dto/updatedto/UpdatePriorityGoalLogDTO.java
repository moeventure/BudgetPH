package com.noor.budget_ph.dto.updatedto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class UpdatePriorityGoalLogDTO {
    private Double paidAmount;
    private LocalDate date;
}
