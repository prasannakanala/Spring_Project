package com.vilt.saraswati.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.vilt.saraswati.client.AuthServiceClient;
import com.vilt.saraswati.client.PlayerClient;
import com.vilt.saraswati.client.TournamentFeignClient;
import com.vilt.saraswati.dto.LoginDto;
import com.vilt.saraswati.dto.LoginResponseDto;
import com.vilt.saraswati.dto.PlayerDto;
//import com.vilt.saraswati.client.TournamentFeignClient;
import com.vilt.saraswati.dto.TeamDto;
//import com.vilt.saraswati.dto.TeamRegistrationDto;
//import com.vilt.saraswati.dto.TeamRegistrationRequest;
import com.vilt.saraswati.dto.TeamRequest;
import com.vilt.saraswati.dto.TeamStatsDto;
import com.vilt.saraswati.dto.TournamentResponseDTO;
import com.vilt.saraswati.dto.UserRegistrationDto;
import com.vilt.saraswati.entity.Team;
import com.vilt.saraswati.exception.InvalidOperationException;
import com.vilt.saraswati.exception.ResourceNotFoundException;

//import com.vilt.saraswati.repository.TeamRegistrationRepository;
import com.vilt.saraswati.repository.TeamRepository;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.*;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;


@Service
@Transactional
public class TeamServiceImpl implements TeamService {

    private final TeamRepository teamRepo;
    
    private final ObjectMapper mapper = new ObjectMapper();
   
    private final TournamentFeignClient tournamentFeignClient;
    private final AuthServiceClient authServiceClient;
    private final PlayerClient playerClient;
    public TeamServiceImpl(TeamRepository teamRepo,
               
                           TournamentFeignClient tournamentFeignClient,
                           PlayerClient playerClient,
                           AuthServiceClient authServiceClient
                           ) {
        this.teamRepo = teamRepo;
		this.tournamentFeignClient = tournamentFeignClient;
		this.authServiceClient = authServiceClient;
		this.playerClient = playerClient;
       
		
		
    }
    
    @Override
	public ResponseEntity<?> registerUser(@Valid UserRegistrationDto user) {
		
		return authServiceClient.registerUser(user);
	}

	@Override
	public ResponseEntity<LoginResponseDto> login(LoginDto dto) {
		
		return authServiceClient.login(dto);
	}
    
    public ResponseEntity<List<TournamentResponseDTO>> getAllTournaments() {
        return tournamentFeignClient.getAllTournaments();
    }
    
    @Override
	public ResponseEntity<TournamentResponseDTO> getTournamentById(Long id) {
    	return tournamentFeignClient.getTournamentById(id);
	}
    
    @Override
    public ResponseEntity<List<TournamentResponseDTO>> getTournamentsByTeam(Long teamId) {
        ResponseEntity<List<TournamentResponseDTO>> response = tournamentFeignClient.getTournamentsByTeam(teamId);
        if (response.getBody() == null || response.getBody().isEmpty()) {
            throw new ResourceNotFoundException("No tournaments found for team with id " + teamId);
        }
        return response;
    }


    // ---------- Reads ----------
    //get all the teams and its details its convert each team entity to the teamDto 
    //by using toDto method to get the data of that format
    @Override
    @Transactional(readOnly = true)
    public List<TeamDto> getAllTeams() {
        return teamRepo.findAll().stream().map(this::toDto).toList();
    }
    
    	
    //it gets the team from id and converts to dto and prints thats team.
    @Override
    @Transactional(readOnly = true)
    public TeamDto getTeam(Long teamId) {
        Team t = teamRepo.findById(teamId)
                .orElseThrow(() -> new ResourceNotFoundException("Team with id " + teamId + " is not found"));
        return toDto(t); //using helper method converts to dto
    }

    @Override
    @Transactional(readOnly = true)
    public TeamStatsDto getTeamStats(Long teamId) {
        Team t = findTeam(teamId); //helper method to get the team by its id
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
        // Extract organizer info from SecurityContext
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !(auth instanceof UsernamePasswordAuthenticationToken)) {
            throw new InvalidOperationException("Authentication required");
        }

        Map<String, Object> details = (Map<String, Object>) auth.getDetails();
        Long organizerId = (Long) details.get("organizerId");
        String organizerName = (String) details.get("organizerName");

        String captainName = null;
        List<TeamDto.PlayerLite> playersList = req.getPlayers() != null ? new ArrayList<>(req.getPlayers()) : new ArrayList<>();

        if (req.getCaptainId() != null) {
            ResponseEntity<PlayerDto> captainResponse = playerClient.getPlayer(req.getCaptainId());
            if (!captainResponse.getStatusCode().is2xxSuccessful() || captainResponse.getBody() == null) {
                throw new ResourceNotFoundException("Captain with id " + req.getCaptainId() + " not found");
            }
            PlayerDto captain = captainResponse.getBody();
            captainName = captain.getName();

            boolean captainAlreadyInPlayers = playersList.stream()
                    .anyMatch(p -> p.getPlayerId().equals(req.getCaptainId()));

            if (!captainAlreadyInPlayers) {
                playersList.add(new TeamDto.PlayerLite(req.getCaptainId(), captainName, "ACTIVE"));
            }
        }

        String playersJson = writePlayers(playersList);

        Team t = Team.builder()
                .name(req.getName())
                .logo(req.getLogo())
                .captainId(req.getCaptainId())
                .captainName(captainName)
                .players(playersJson)
                .matchesPlayed(0)
                .wins(0)
                .losses(0)
                .organizerId(organizerId)        // From JWT token
                .organizerName(organizerName)    // From JWT token
                .build();

        return toDto(teamRepo.save(t));
    }




//    @Override
//    public TeamDto updateTeam(Long teamId, TeamRequest req) {
//        Team t = findTeam(teamId);
//
//        if (req.getName() != null) t.setName(req.getName());
//        if (req.getLogo() != null) t.setLogo(req.getLogo());
//
//        if (req.getCaptainId() != null) {
//            t.setCaptainId(req.getCaptainId());
//            t.setCaptainName("Captain_" + req.getCaptainId()); // stub
//        }
//
//        return toDto(t); // ✅ return TeamDto, not TeamRequest
//    }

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

        // Fetch player details via Feign Client
        ResponseEntity<PlayerDto> playerResponse = playerClient.getPlayer(playerId);

        if (!playerResponse.getStatusCode().is2xxSuccessful() || playerResponse.getBody() == null) {
            throw new ResourceNotFoundException("Player with id " + playerId + " not found in Player Management Service");
        }

        PlayerDto player = playerResponse.getBody();
        String playerName = player.getName();

        List<TeamDto.PlayerLite> list = readPlayers(t.getPlayers());
        boolean exists = list.stream().anyMatch(p -> p.getPlayerId().equals(playerId));

        if (exists) {
            throw new InvalidOperationException("Player with id " + playerId + " already exists in the team");
        }

        list.add(new TeamDto.PlayerLite(playerId, playerName, "ACTIVE"));
        t.setPlayers(writePlayers(list));

        return toDto(teamRepo.save(t));
    }



    @Override
    public TeamDto removePlayer(Long teamId, Long playerId) {
        Team t = findTeam(teamId);
        List<TeamDto.PlayerLite> list = readPlayers(t.getPlayers());

        // Check if player exists
        boolean playerExists = list.stream()
                .anyMatch(pl -> Objects.equals(pl.getPlayerId(), playerId));
        if (!playerExists) {
            throw new ResourceNotFoundException("Player with id " + playerId + " not found in team " + teamId);
        }

        // Remove player
        list.removeIf(pl -> Objects.equals(pl.getPlayerId(), playerId));
        t.setPlayers(writePlayers(list));

        // Update captain if removed
        if (Objects.equals(t.getCaptainId(), playerId)) {
            t.setCaptainId(null);
            t.setCaptainName(null);
        }

        return toDto(t);
    }


    @Override
    public TeamDto changeCaptain(Long teamId, Long captainId) {
        Team t = findTeam(teamId);

        // Fetch player details via Feign Client
        ResponseEntity<PlayerDto> captainResponse = playerClient.getPlayer(captainId);
        if (!captainResponse.getStatusCode().is2xxSuccessful() || captainResponse.getBody() == null) {
            throw new ResourceNotFoundException("Captain with id " + captainId + " not found in Player Service");
        }

        PlayerDto captain = captainResponse.getBody();
        String captainName = captain.getName();

        List<TeamDto.PlayerLite> list = readPlayers(t.getPlayers());
        boolean inRoster = list.stream().anyMatch(pl -> Objects.equals(pl.getPlayerId(), captainId));

        if (!inRoster) {
            list.add(new TeamDto.PlayerLite(captainId, captainName, "ACTIVE"));
            t.setPlayers(writePlayers(list));
        }

        t.setCaptainId(captainId);
        t.setCaptainName(captainName);

        return toDto(teamRepo.save(t));
    }

    @Override
    public TeamStatsDto updateTeamStats(Long teamId, TeamStatsDto statsRequest) {
        Team team = teamRepo.findById(teamId)
                .orElseThrow(() -> new ResourceNotFoundException("Team with id " + teamId + " not found"));

        // Update stats
        team.setMatchesPlayed(statsRequest.getMatchesPlayed());
        team.setWins(statsRequest.getWins());
        team.setLosses(statsRequest.getLosses());

        Team updatedTeam = teamRepo.save(team);

        return TeamStatsDto.builder()
                .teamId(updatedTeam.getTeamId())
                .matchesPlayed(updatedTeam.getMatchesPlayed())
                .wins(updatedTeam.getWins())
                .losses(updatedTeam.getLosses())
                .build();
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
                .organizerId((long) t.getOrganizerId())    // Cast int → Long
                .organizerName(t.getOrganizerName())      // Add organizerName mapping
                .build();
    }


	

	

	
}
