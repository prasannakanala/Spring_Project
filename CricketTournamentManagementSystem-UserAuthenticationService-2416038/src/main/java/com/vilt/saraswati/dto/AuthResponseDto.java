package com.vilt.saraswati.dto;

import java.time.LocalDateTime;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;



@Data
@Getter
@Setter
@AllArgsConstructor
public class AuthResponseDto {
    private String token;
    private LocalDateTime expiresAt;
}

