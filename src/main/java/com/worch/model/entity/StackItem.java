package com.worch.model.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(
        name = "stack_items",
        uniqueConstraints = {
                @UniqueConstraint(name = "uq_stack_items_stack_position", columnNames = {"stack_id", "position"}),
                @UniqueConstraint(name = "uq_stack_items_stack_choice", columnNames = {"stack_id", "choice_id"})
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StackItem {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", columnDefinition = "uuid", updatable = false, nullable = false)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "stack_id", nullable = false)
    private Stack stack;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "choice_id", nullable = false)
    private Choice choice;

    @Column(name = "position", nullable = false)
    private int position;
}
