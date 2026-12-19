package com.backend.WeColab.entity;

import jakarta.persistence.*;
import lombok.*;

// Join entity for Card <-> Label (many-to-many).
@Entity
@Table(
    name = "card_labels",
    uniqueConstraints = @UniqueConstraint(columnNames = {"card_id", "label_id"})
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = {"card", "label"})
public class CardLabel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "card_id", nullable = false)
    private Card card;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "label_id", nullable = false)
    private Label label;

}
