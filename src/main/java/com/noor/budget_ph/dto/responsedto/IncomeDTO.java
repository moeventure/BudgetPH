package com.noor.budget_ph.dto.responsedto;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class IncomeDTO {
    private Long incomeId;
    private BigDecimal amount;
    private Long categoryId;
    private LocalDate date;
}
