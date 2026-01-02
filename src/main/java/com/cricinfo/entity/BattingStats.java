package com.cricinfo.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "batting_stats")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BattingStats {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Relation to Player
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "player_id", nullable = false)
    private Player player;

    @Column(name = "runs_scored", nullable = false)
    private Integer runsScored;

    @Column(name = "balls_faced")
    private Integer ballsFaced;

    // Relation to BattingShot
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "shot_id", nullable = false)
    private BattingShot shot;

    // Relation to Pitch
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pitch_id", nullable = false)
    private Pitch pitch;

    @Column(name = "match_date")
    private LocalDate matchDate;
}
