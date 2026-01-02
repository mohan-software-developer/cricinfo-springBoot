package com.cricinfo.repository;

import com.cricinfo.entity.BowlingStats;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BowlingStatsRepository extends JpaRepository<BowlingStats, Long> {

    List<BowlingStats> findByPlayerId(Long playerId);

    List<BowlingStats> findByVariationId(Long variationId);

    List<BowlingStats> findByPitchId(Long pitchId);

    List<BowlingStats> findByBatterId(Long batterId);

    List<BowlingStats> findByShotId(Long shotId);
}
