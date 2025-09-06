package com.vilt.saraswati.exception;

public class TeamAlreadyAssignedException extends RuntimeException {
    public TeamAlreadyAssignedException(Long teamId, Long tournamentId) {
        super("Team " + teamId + " is already assigned to tournament " + tournamentId);
    }
}