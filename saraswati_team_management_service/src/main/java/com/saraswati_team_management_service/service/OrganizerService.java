package com.saraswati_team_management_service.service;

import org.springframework.stereotype.Service;

import com.saraswati_team_management_service.dto.OrganizerDTO;
import com.saraswati_team_management_service.entity.Organizer;
import com.saraswati_team_management_service.exception.ResourceNotFoundException;
import com.saraswati_team_management_service.repository.OrganizerRepository;


@Service
public class OrganizerService {
    private final OrganizerRepository repo;

    public OrganizerService(OrganizerRepository repo) { this.repo = repo; }

    public OrganizerDTO getOrganizer(Long id) {
        Organizer o = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Organizer not found: " + id));
        return OrganizerDTO.builder()
                .organizerId(o.getOrganizerId())
                .name(o.getName())
                .email(o.getEmail())
                .phone(o.getPhone())
                .build();
    }
}
