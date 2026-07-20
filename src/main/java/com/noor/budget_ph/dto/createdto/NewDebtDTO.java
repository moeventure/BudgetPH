package com.noor.budget_ph.dto.createdto;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class NewDebtDTO {

    @NotNull(message="Name must not be blank")
    private String name;

    @NotNull(message="Date must not be blank")
    private LocalDate date;

    @NotNull(message="Amount must not be blank")
    @Digits(integer = 9, fraction = 2)
    private BigDecimal debtAmount;

    @NotNull(message="Type must not be blank")
    private String typeOfDebt;

    @NotNull(message="Interest Rate must not be blank")
    @Digits(integer = 3, fraction = 2)
    private String interestRate;

}
