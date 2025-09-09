package com.vilt.saraswati.service;

import org.springframework.stereotype.Service;

import com.vilt.saraswati.dto.OrganizerDTO;
import com.vilt.saraswati.entity.Organizer;
import com.vilt.saraswati.exception.ResourceNotFoundException;
import com.vilt.saraswati.repository.OrganizerRepository;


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
