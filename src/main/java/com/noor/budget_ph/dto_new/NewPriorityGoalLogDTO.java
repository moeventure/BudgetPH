package com.noor.budget_ph.dto_new;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.mapstruct.Mapper;

import java.time.LocalDate;

@Data
public class NewPriorityGoalLogDTO {

    @NotNull(message = "Paid Amount must not be blank")
    @Digits(integer = 9, fraction = 2)
    private double paidAmount;

    @NotNull(message = "Date must not be blank")
    private LocalDate date;

    @NotNull(message = "Goal ID must not be blank")
    private Long goalId;

}
