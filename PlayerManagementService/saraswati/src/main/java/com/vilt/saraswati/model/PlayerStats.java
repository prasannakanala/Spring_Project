package com.vilt.saraswati.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.Check;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PlayerStats {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @OneToOne
    @JoinColumn(name = "player_id", nullable = false,unique = true)
    @JsonIgnore
    private Player player;


    @Column(nullable = false)
    private int matchesPlayed;


    private long runScored;

    private int wicketsTaken;

    private double battingAverage;

    private double bowlingAverage;

    @CreationTimestamp
    @Column(updatable = false)

    private LocalDateTime createdAt;

}
