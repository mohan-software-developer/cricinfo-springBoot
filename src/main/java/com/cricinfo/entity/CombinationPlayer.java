package com.cricinfo.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "combination_player")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CombinationPlayer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "combination_id", nullable = false)
    private Combination combination;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "player_id", nullable = false)
    private Player player;

    @Column(name = "position")
    private Integer position;

    @Column(name = "is_impact_player", nullable = false)
    private Boolean isImpactPlayer = false;

    @Column(name = "is_captain", nullable = false)
    private Boolean isCaptain = false;

    @Column(name = "is_vice_captain", nullable = false)
    private Boolean isViceCaptain = false;
}
