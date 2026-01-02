package com.cricinfo.repository;

import com.cricinfo.entity.BattingStats;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BattingStatsRepository extends JpaRepository<BattingStats, Long> {

    List<BattingStats> findByPlayerId(Long playerId);

    List<BattingStats> findByPitchId(Long pitchId);

    List<BattingStats> findByShotId(Long shotId);
}
