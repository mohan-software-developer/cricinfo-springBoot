package com.cricinfo.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "batting_shot")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BattingShot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;
}
