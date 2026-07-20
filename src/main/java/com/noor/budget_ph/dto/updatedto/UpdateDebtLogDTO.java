package com.noor.budget_ph.dto.updatedto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class UpdateDebtLogDTO {
    private BigDecimal paidAmount;
    private LocalDate date;
}
