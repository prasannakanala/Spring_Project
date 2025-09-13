package com.vilt.saraswati.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = "team")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Team {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long teamId;

    @Column(nullable = false, length = 100)
    private String name;

    private String logo;

    private Long captainId;          // from Player service
    private String captainName;

    // players JSON payload stored as string (MySQL JSON column)
    @Column(columnDefinition = "json")
    private String players;

    private int matchesPlayed = 0;
    private int wins = 0;
    private int losses = 0;
    private Long organizerId;
    private String organizerName;



    
}
