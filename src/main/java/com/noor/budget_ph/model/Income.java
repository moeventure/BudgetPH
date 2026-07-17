package com.noor.budget_ph.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Data
@Entity
@Table(name = "income")
public class Income extends BaseEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "income_id")
    private int incomeId;
    private double amount;
    @Column(name = "static")
    private boolean staticType;
    private Date date;
    private boolean deleteFlag;
    private int categoryId;

    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "username", referencedColumnName = "username", nullable = false)
    private User userIncome;
}
