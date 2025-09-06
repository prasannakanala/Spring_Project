package com.vilt.saraswati.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

import com.vilt.saraswati.entity.Organizer;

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

    // FK to organizer
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "organizer_id")
    private Organizer organizer;

    @Column(name = "created_at", nullable = false, updatable = false,
            insertable = false, columnDefinition = "datetime(6) default current_timestamp(6)")
    private Instant createdAt;

    
}
