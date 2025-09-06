package com.vilt.saraswati.model;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
@Embeddable
public class TournamentTeamId implements Serializable {

    private Long tournamentId;
    private Long teamId;

    public TournamentTeamId() {}

    public TournamentTeamId(Long tournamentId, Long teamId) {
        this.tournamentId = tournamentId;
        this.teamId = teamId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TournamentTeamId)) return false;
        TournamentTeamId that = (TournamentTeamId) o;
        return Objects.equals(tournamentId, that.tournamentId) &&
               Objects.equals(teamId, that.teamId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(tournamentId, teamId);
    }
}
