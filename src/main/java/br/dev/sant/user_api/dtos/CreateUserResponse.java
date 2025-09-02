package br.dev.sant.user_api.dtos;

import java.time.LocalDateTime;
import java.util.UUID;

import lombok.Data;

@Data
public class CreateUserResponse {

	private UUID id;
	private String name;
	private String username;
	private String email;
	private String role;
	private LocalDateTime createdAt;
	
}
