package com.noor.budget_ph.dto.responsedto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class DebtLogDTO {
    private Long debtLogId;
    private BigDecimal paidAmount;
}
