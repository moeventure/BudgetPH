package com.noor.budget_ph.dto.createdto;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class NewDebtLogDTO {

    @NotNull(message="Amount must not be blank")
    @Digits(integer = 9, fraction = 2)
    private BigDecimal paidAmount;

    @NotNull(message="Date must not be blank")
    private LocalDate date;

    @NotNull(message="Date must not be blank")
    private Long debtId;

}
