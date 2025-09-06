package com.vilt.saraswati.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vilt.saraswati.model.TournamentTeam;
import com.vilt.saraswati.model.TournamentTeamId;

@Repository
public interface TournamentTeamsRepo extends JpaRepository<TournamentTeam, TournamentTeamId> {

    // Find all teams in a tournament
    List<TournamentTeam> findByTournament_Id(Long tournamentId);

    // Find all tournaments for a given team
    List<TournamentTeam> findById_TeamId(Long teamId);
	
}
