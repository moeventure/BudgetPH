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
@Table(name = "priority_goal")
public class PriorityGoal extends BaseEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long priorityGoalId;
    private String name;
    private BigDecimal goalAmount;
    private int level;
    private boolean deleteFlag;
    private LocalDate date;
    private LocalDate lastDeleted;

    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "username", referencedColumnName = "username", nullable = false)
    private User userGoal;

    @OneToMany(mappedBy = "priorityGoal", fetch = FetchType.LAZY, cascade = CascadeType.PERSIST, targetEntity = PriorityGoalLog.class)
    private List<PriorityGoalLog> goalLog;
}
