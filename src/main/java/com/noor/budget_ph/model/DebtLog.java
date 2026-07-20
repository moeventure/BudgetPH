package com.noor.budget_ph.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "debt_log")
public class DebtLog extends BaseEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long debtLogId;
    private BigDecimal paidAmount;
    private LocalDate date;
    private LocalDate lastDeleted;

    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "debt_id", referencedColumnName = "debtId", nullable = false)
    private Debt debt;
}
