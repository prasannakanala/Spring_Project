package com.vilt.saraswati.exception;

public class CancelledTournamentException extends RuntimeException {
    public CancelledTournamentException() {
        super("Cannot change status of a Cancelled Tournament");
    }
}