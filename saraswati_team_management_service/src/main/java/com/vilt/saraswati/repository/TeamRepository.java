package com.vilt.saraswati.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vilt.saraswati.entity.Team;

import java.util.List;

public interface TeamRepository extends JpaRepository<Team, Long> {
    List<Team> findByOrganizer_OrganizerId(Long organizerId);
}
