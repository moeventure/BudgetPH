package com.noor.budget_ph.dto.updatedto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class UpdateDebtDTO {
    private String name;
    private LocalDate date;
    private BigDecimal debtAmount;
    private String typeOfDebt;
    private String interestRate;
}
