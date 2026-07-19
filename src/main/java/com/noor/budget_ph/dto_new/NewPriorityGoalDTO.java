package com.noor.budget_ph.dto_new;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class NewPriorityGoalDTO {
    @NotNull(message="Name must not be blank")
    private String name;
    @NotNull(message="Goal Amount must not be blank")
    @Digits(integer = 9, fraction = 2, message = "Invalid currency format")
    private BigDecimal goalAmount;
    @NotNull(message="Level must not be blank")
    @Digits(integer = 3, fraction = 0)
    private int level;
}
