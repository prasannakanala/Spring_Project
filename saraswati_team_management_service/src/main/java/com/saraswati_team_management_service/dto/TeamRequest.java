package com.saraswati_team_management_service.dto;

import jakarta.validation.constraints.Size;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TeamRequest {
    @Size(max = 100)
    private String name;

    @Size(max = 255)
    private String logo;

    private Long captainId;
}
