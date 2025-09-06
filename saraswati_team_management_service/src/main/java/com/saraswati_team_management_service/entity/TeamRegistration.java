package com.saraswati_team_management_service.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "team_registration")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class TeamRegistration {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long regId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "team_id", nullable = false)
    private Team team;

    @Column(name = "tournament_id", nullable = false)
    private Long tournamentId;

    @Column(name = "reg_date", nullable = false)
    private LocalDate regDate;
}
