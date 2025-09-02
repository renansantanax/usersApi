package br.dev.sant.user_api.dtos;

import java.time.LocalDateTime;
import java.util.UUID;

import lombok.Data;

@Data
public class AuthenticateUserResponse {

	private UUID id;
	private String name;
	private String username;
	private String role;
	private LocalDateTime accessedAt;
	private LocalDateTime expiresAt;
	private String accessToken;
	
}
