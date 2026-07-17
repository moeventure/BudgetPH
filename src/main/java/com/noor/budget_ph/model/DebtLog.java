package com.noor.budget_ph.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "debt_log")
public class DebtLog extends BaseEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int debtLogId;
    private double paidAmount;

    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "debt_id", referencedColumnName = "debtId", nullable = false)
    private Debt debt;
}
