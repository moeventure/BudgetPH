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
@Table(name = "expense")
public class Expense extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "expense_id")
    private Long expenseId;
    private String type;
    private BigDecimal amount;
    @Column(name = "static")
    private boolean staticType;
    private LocalDate date;
    private Long categoryId;
    private boolean deleteFlag;

    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "username", referencedColumnName = "username", nullable = false)
    private User userExpense;

    @Override
    public String toString() {
        return "Expense{" +
                "expenseId=" + expenseId +
                ", type='" + type + '\'' +
                ", amount=" + amount +
                ", staticType=" + staticType +
                ", date=" + date +
                ", categoryId=" + categoryId +
                ", deleteFlag=" + deleteFlag +
                ", userExpense=" + userExpense +
                '}';
    }
}
