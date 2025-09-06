package com.vilt.saraswati.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vilt.saraswati.entity.Team;
import com.vilt.saraswati.entity.TeamRegistration;

import java.util.List;

public interface TeamRegistrationRepository extends JpaRepository<TeamRegistration, Long> {
    List<TeamRegistration> findByTeam(Team team);
    boolean existsByTeam_TeamId(Long teamId);
}
