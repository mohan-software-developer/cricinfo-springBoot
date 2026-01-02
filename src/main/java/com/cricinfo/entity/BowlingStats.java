package com.cricinfo.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "bowling_stats")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BowlingStats {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Bowler (player)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "player_id", nullable = false)
    private Player player;

    @Column(name = "runs_conceded", nullable = false)
    private Integer runsConceded;

    @Column(name = "wickets", nullable = false)
    private Integer wickets;

    @Column(name = "balls_bowled")
    private Integer ballsBowled;

    // Bowling variation
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "variation_id", nullable = false)
    private BowlingVariation variation;

    // Pitch
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pitch_id", nullable = false)
    private Pitch pitch;

    // Batter (optional, nullable)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "batter_id")
    private Player batter;

    // Shot (optional, nullable)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "shot_id")
    private BattingShot shot;

    @Column(name = "match_date")
    private LocalDate matchDate;
}
