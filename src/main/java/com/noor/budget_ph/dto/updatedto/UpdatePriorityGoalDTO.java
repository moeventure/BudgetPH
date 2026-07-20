package com.noor.budget_ph.dto.updatedto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class UpdatePriorityGoalDTO {
    private String name;
    private BigDecimal goalAmount;
    private Integer level;
    private LocalDate date;
}
