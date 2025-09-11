package com.vilt.saraswati.Repository;

import com.vilt.saraswati.Model.Player;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PlayerRepository extends JpaRepository<Player, Long> {
    List<Player> findByTeamId(int teamId);

    Optional<Object> findByName(String name);
}
