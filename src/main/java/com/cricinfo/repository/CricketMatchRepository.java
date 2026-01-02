package com.cricinfo.repository;

import com.cricinfo.entity.CricketMatch;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CricketMatchRepository extends JpaRepository<CricketMatch, Long> {
}
