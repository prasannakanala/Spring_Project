package com.saraswati_team_management_service.dto;

import lombok.*;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class OrganizerDTO {
    private Long organizerId;
    private String name;
    private String email;
    private String phone;
}
