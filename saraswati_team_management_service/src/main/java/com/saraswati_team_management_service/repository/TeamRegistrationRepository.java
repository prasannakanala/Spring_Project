package com.saraswati_team_management_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.saraswati_team_management_service.entity.Team;
import com.saraswati_team_management_service.entity.TeamRegistration;

import java.util.List;

public interface TeamRegistrationRepository extends JpaRepository<TeamRegistration, Long> {
    List<TeamRegistration> findByTeam(Team team);
    boolean existsByTeam_TeamId(Long teamId);
}
