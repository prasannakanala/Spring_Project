package com.vilt.saraswati.exception;

public class TeamNotFoundException extends ResourceNotFoundException {
    public TeamNotFoundException(Long id) {
        super("Team with id " + id + " is not found");
    }
}

class PlayerNotFoundException extends ResourceNotFoundException {
    public PlayerNotFoundException(Long id) {
        super("Player with id " + id + " is not found");
    }
}
