package com.cricinfo.repository;

import com.cricinfo.entity.Pitch;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PitchRepository extends JpaRepository<Pitch, Long> {

    List<Pitch> findByVenueId(Long venueId);

    List<Pitch> findByFavours(String favours);
}
