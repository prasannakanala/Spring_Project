package com.vilt.saraswati.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.vilt.saraswati.client.PlayerClient;
import com.vilt.saraswati.client.TournamentFeignClient;
import com.vilt.saraswati.dto.PlayerDto;
//import com.vilt.saraswati.client.TournamentFeignClient;
import com.vilt.saraswati.dto.TeamDto;
//import com.vilt.saraswati.dto.TeamRegistrationDto;
//import com.vilt.saraswati.dto.TeamRegistrationRequest;
import com.vilt.saraswati.dto.TeamRequest;
import com.vilt.saraswati.dto.TeamStatsDto;
import com.vilt.saraswati.dto.TournamentResponseDTO;
import com.vilt.saraswati.entity.Organizer;
import com.vilt.saraswati.entity.Team;
import com.vilt.saraswati.exception.InvalidOperationException;
import com.vilt.saraswati.exception.ResourceNotFoundException;
import com.vilt.saraswati.repository.OrganizerRepository;
//import com.vilt.saraswati.repository.TeamRegistrationRepository;
import com.vilt.saraswati.repository.TeamRepository;

import feign.FeignException;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.*;

@Service
@Transactional
public class TeamServiceImpl implements TeamService {

    private final TeamRepository teamRepo;
    private final OrganizerRepository organizerRepo;
   // private final TeamRegistrationRepository regRepo;
    private final ObjectMapper mapper = new ObjectMapper();
   
    private final TournamentFeignClient tournamentFeignClient;
    private final PlayerClient playerClient;
    public TeamServiceImpl(TeamRepository teamRepo,
                           OrganizerRepository organizerRepo,
                           TournamentFeignClient tournamentFeignClient,
                           PlayerClient playerClient
                           ) {
        this.teamRepo = teamRepo;
        this.organizerRepo = organizerRepo;
		this.tournamentFeignClient = tournamentFeignClient;
		this.playerClient = playerClient;;
       
		
		
    }
    
    public ResponseEntity<List<TournamentResponseDTO>> getAllTournaments() {
        return tournamentFeignClient.getAllTournaments();
    }
    public ResponseEntity<TournamentResponseDTO> getTournamentById(Long id) {
        return tournamentFeignClient.getTournamentById(id);
    }
    @Override
	public ResponseEntity<List<TournamentResponseDTO>> getTournamentsByTeam(Long teamId) {
		return tournamentFeignClient.getTournamentsByTeam(teamId);
	}

    // ---------- Reads ----------
    @Override
    @Transactional(readOnly = true)
    public List<TeamDto> getAllTeams() {
        return teamRepo.findAll().stream().map(this::toDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public TeamDto getTeam(Long teamId) {
        Team t = teamRepo.findById(teamId)
                .orElseThrow(() -> new ResourceNotFoundException("Team with id " + teamId + " is not found"));
        return toDto(t);
    }

    @Override
    @Transactional(readOnly = true)
    public TeamStatsDto getTeamStats(Long teamId) {
        Team t = findTeam(teamId);
        return TeamStatsDto.builder()
                .teamId(t.getTeamId())
                .matchesPlayed(t.getMatchesPlayed())
                .wins(t.getWins())
                .losses(t.getLosses())
                .build();
    }

    // ---------- Writes ----------
    @Override
    public TeamDto createTeam(TeamDto req) {
        Organizer organizer = organizerRepo.findById(req.getOrganizerId())
                .orElseThrow(() -> new ResourceNotFoundException("Organizer not found: " + req.getOrganizerId()));

        List<TeamDto.PlayerLite> validatedPlayers = new ArrayList<>();

        if (req.getPlayers() != null) {
            for (TeamDto.PlayerLite playerLite : req.getPlayers()) {
                Long playerId = playerLite.getPlayerId();
                try {
                    // Call player microservice to ensure player exists
                    ResponseEntity<PlayerDto> response = playerClient.getPlayer(playerId);

                    // Use actual player name from PlayerDto
                    String playerName = response.getBody().getName();

                    validatedPlayers.add(new TeamDto.PlayerLite(playerId, playerName,"Active"));
                } catch (FeignException.NotFound e) {
                    throw new IllegalArgumentException("Player not found with id: " + playerId);
                }
            }
        }

        String playersJson = writePlayers(validatedPlayers);

        Team t = Team.builder()
                .name(req.getName())
                .logo(req.getLogo())
                .captainId(req.getCaptainId())
                .captainName(req.getCaptainId() != null ? "Captain_" + req.getCaptainId() : null)
                .players(playersJson)   // save validated players as JSON
                .organizer(organizer)
                .matchesPlayed(0)
                .wins(0)
                .losses(0)
                .build();

        return toDto(teamRepo.save(t));
    }



    @Override
    public TeamDto updateTeam(Long teamId, TeamRequest req) {
        Team t = findTeam(teamId);

        if (req.getName() != null) t.setName(req.getName());
        if (req.getLogo() != null) t.setLogo(req.getLogo());

        if (req.getCaptainId() != null) {
            t.setCaptainId(req.getCaptainId());
            t.setCaptainName("Captain_" + req.getCaptainId()); // stub
        }

        return toDto(t); // ✅ return TeamDto, not TeamRequest
    }

//   @Override
    public void deleteTeam(Long teamId) {
        Team t = teamRepo.findById(teamId)
                .orElseThrow(() -> new ResourceNotFoundException("Team with id " + teamId + " not found"));
        teamRepo.delete(t);
    }


    @Override
    public TeamDto addPlayer(Long teamId, Long playerId) {
        Team t = teamRepo.findById(teamId)
                .orElseThrow(() -> new ResourceNotFoundException("Team with id " + teamId + " is not found"));

        List<TeamDto.PlayerLite> list = readPlayers(t.getPlayers());

        boolean exists = list.stream().anyMatch(p -> p.getPlayerId().equals(playerId));
        if (exists) {
            throw new IllegalArgumentException("Player with id " + playerId + " already exists in team " + teamId);
        }

        try {
            // Validate player existence and get player name
            ResponseEntity<PlayerDto> response = playerClient.getPlayer(playerId);
            String playerName = response.getBody().getName();

            // Add player with actual name
            list.add(new TeamDto.PlayerLite(playerId, playerName,"Active"));
        } catch (FeignException.NotFound e) {
            throw new IllegalArgumentException("Player not found with id: " + playerId);
        }

        t.setPlayers(writePlayers(list));
        return toDto(teamRepo.save(t));
    }


    @Override
    public TeamDto removePlayer(Long teamId, Long playerId) {
        Team t = findTeam(teamId);
        List<TeamDto.PlayerLite> list = readPlayers(t.getPlayers());
        list.removeIf(pl -> Objects.equals(pl.getPlayerId(), playerId));
        t.setPlayers(writePlayers(list));

        if (Objects.equals(t.getCaptainId(), playerId)) {
            t.setCaptainId(null);
            t.setCaptainName(null);
        }
        return toDto(t);
    }

    @Override
    public TeamDto changeCaptain(Long teamId, Long captainId) {
        Team t = findTeam(teamId);

        List<TeamDto.PlayerLite> list = readPlayers(t.getPlayers());
        boolean inRoster = list.stream().anyMatch(pl -> Objects.equals(pl.getPlayerId(), captainId));
        if (!inRoster) {
            list.add(new TeamDto.PlayerLite(captainId, "Player_" + captainId, "ACTIVE"));
            t.setPlayers(writePlayers(list));
        }

        t.setCaptainId(captainId);
        t.setCaptainName("Captain_" + captainId); // stub
        return toDto(t);
    }

    // ---------- Helpers ----------
    private Team findTeam(Long id) {
        return teamRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Team not found: " + id));
    }

    private List<TeamDto.PlayerLite> readPlayers(String json) {
        try {
            if (json == null || json.isBlank()) return new ArrayList<>();
            return mapper.readValue(json, new TypeReference<>() {});
        } catch (Exception e) { return new ArrayList<>(); }
    }

    private String writePlayers(List<TeamDto.PlayerLite> players) {
        try { return mapper.writeValueAsString(players); }
        catch (Exception e) { return "[]"; }
    }

    private TeamDto toDto(Team t) {
        return TeamDto.builder()
                .teamId(t.getTeamId())
                .name(t.getName())
                .logo(t.getLogo())
                .captainId(t.getCaptainId())
                .captainName(t.getCaptainName())
                .players(readPlayers(t.getPlayers()))
                .matchesPlayed(t.getMatchesPlayed())
                .wins(t.getWins())
                .losses(t.getLosses())
                .organizerId(t.getOrganizer() != null ? t.getOrganizer().getOrganizerId() : null)
                .createdAt(t.getCreatedAt())
                .build();
    }

	
}
