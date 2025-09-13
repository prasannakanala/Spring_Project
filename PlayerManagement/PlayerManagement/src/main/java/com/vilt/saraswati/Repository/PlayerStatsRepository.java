package com.vilt.saraswati.repository;

import com.vilt.saraswati.model.PlayerStats;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlayerStatsRepository extends JpaRepository<PlayerStats,Long> {
}
