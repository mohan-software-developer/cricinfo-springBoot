package com.cricinfo.repository;

import com.cricinfo.entity.BattingShot;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BattingShotRepository extends JpaRepository<BattingShot, Long> {

    Optional<BattingShot> findByName(String name);
}
