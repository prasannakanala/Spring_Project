package com.vilt.saraswati.Repository;

import com.vilt.saraswati.Model.PlayerStats;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PlayerStatsRepository extends JpaRepository<PlayerStats,Long> {
}
