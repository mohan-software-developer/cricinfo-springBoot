package com.cricinfo.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "pitch")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Pitch {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    /**
     * Many pitches belong to one venue
     * FK: pitch.venue_id → venue.id
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "venue_id", nullable = false)
    private Venue venue;

    @Column(length = 20)
    private String favours;
}
