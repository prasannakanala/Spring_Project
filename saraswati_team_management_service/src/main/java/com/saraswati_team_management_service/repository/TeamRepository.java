package com.saraswati_team_management_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.saraswati_team_management_service.entity.Team;

import java.util.List;

public interface TeamRepository extends JpaRepository<Team, Long> {
    List<Team> findByOrganizer_OrganizerId(Long organizerId);
}
