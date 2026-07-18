package com.noor.budget_ph.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "user")
public class User {
    @Id
    @Column(name = "username")
    @NotNull
    private String username;

    @NotNull
    private String name;

    @NotNull @Email
    @Column(name = "email_address")
    private String emailAddress;

    @NotNull
    @Column(name = "password")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String password;

    @OneToMany(mappedBy = "userIncome", fetch = FetchType.LAZY, cascade = CascadeType.PERSIST, targetEntity = Income.class)
    private List<Income> incomeList;
    @OneToMany(mappedBy = "userExpense", fetch = FetchType.LAZY, cascade = CascadeType.PERSIST, targetEntity = Expense.class)
    private List<Expense> expenseList;
    @OneToMany(mappedBy = "userGoal", fetch = FetchType.LAZY, cascade = CascadeType.PERSIST, targetEntity = PriorityGoal.class)
    private List<PriorityGoal> goalList;
    @OneToMany(mappedBy = "userDebt", fetch = FetchType.LAZY, cascade = CascadeType.PERSIST, targetEntity = Debt.class)
    private List<Debt> debtList;
}
