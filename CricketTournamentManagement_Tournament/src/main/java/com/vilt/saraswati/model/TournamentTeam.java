package com.vilt.saraswati.model;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "tournament_teams")
public class TournamentTeam {

    @EmbeddedId
    private TournamentTeamId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("tournamentId")
    @JoinColumn(name = "tournament_id")
    private Tournament tournament;

    // teamId is stored in TournamentTeamId, no direct relation to Team entity here

    public TournamentTeam() {}

    public TournamentTeam(Tournament tournament, Long teamId) {
        this.tournament = tournament;
        this.id = new TournamentTeamId(tournament.getId(), teamId);
    }

}