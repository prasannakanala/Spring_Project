package com.vilt.saraswati.client;

import org.springframework.stereotype.Component;

import com.vilt.saraswati.dto.TournamentResponseDTO;
import com.vilt.saraswati.dto.TournamentTeamRequestDTO;
import com.vilt.saraswati.dto.TournamentTeamResponseDTO;

import java.util.List;
import java.util.Collections;

@Component
public class TournamentFeignClientFallback implements TournamentFeignClient {

    @Override
    public List<TournamentResponseDTO> getAllTournaments() {
        return Collections.emptyList();  // Fallback returns empty list
    }

    @Override
    public TournamentTeamResponseDTO registerTeamToTournament(TournamentTeamRequestDTO dto) {
        return new TournamentTeamResponseDTO();  // Return empty or error object
    }
}

