package com.noor.budget_ph.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "priority_goal_log")
public class PriorityGoalLog extends BaseEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int priorityGoalLogId;
    private double paidAmount;
    private LocalDate date;
    private LocalDate lastDeleted;

    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "priority_goal_id", referencedColumnName = "priorityGoalId", nullable = false)
    private PriorityGoal priorityGoal;
}
