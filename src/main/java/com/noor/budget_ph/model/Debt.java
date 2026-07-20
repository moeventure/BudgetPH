package com.noor.budget_ph.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "debt")
public class Debt extends BaseEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long debtId;
    private String name;
    private BigDecimal debtAmount;
    private String typeOfDebt;
    private String interestRate;
    private LocalDate lastDeleted;
    private LocalDate date;

    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "username", referencedColumnName = "username", nullable = false)
    private User userDebt;

    @OneToMany(mappedBy = "debt", fetch = FetchType.LAZY, cascade = CascadeType.PERSIST, targetEntity = DebtLog.class)
    private List<DebtLog> debtLog;
}
