package com.noor.budget_ph.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Data
@Entity
@Table(name = "expense")
public class Expense {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "expense_id")
    private int expenseId;
    private String type;
    private double amount;
    @Column(name = "static")
    private boolean staticType;
    private Date date;
    private boolean deleteFlag;
    private int categoryId;

    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "username", referencedColumnName = "username", nullable = false)
    private User userExpense;
}
