package com.noor.budget_ph.dto.deletedto;

import lombok.Data;

import java.util.List;

@Data
public class DeleteDebtLogDTO {
    private List<Long> debtLogIds;
}
