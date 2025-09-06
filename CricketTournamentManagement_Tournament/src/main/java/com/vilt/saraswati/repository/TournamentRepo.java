package com.vilt.saraswati.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vilt.saraswati.model.Tournament;

@Repository
public interface TournamentRepo extends JpaRepository<Tournament, Long> {

}
