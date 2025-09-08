package com.vilt.saraswati.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserProfileDto {
	
	private Long id;
	private String username;
	private String email;
	private String role;
	

}
