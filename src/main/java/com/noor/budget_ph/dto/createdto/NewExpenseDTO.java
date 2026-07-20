package com.noor.budget_ph.dto.createdto;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class NewExpenseDTO {

    @NotNull(message="Category ID must not be blank")
    private int categoryId;

    @NotNull(message = "Type must not be blank")
    private String type;

    @NotNull(message = "Static must not be blank")
    private boolean staticType;

    @NotNull(message = "Date must not be blank")
    private LocalDate date;

    @NotNull(message = "Amount must not be blank")
    @Digits(integer = 9, fraction = 2, message = "Invalid amount")
    private double amount;

}
