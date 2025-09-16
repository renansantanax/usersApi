package br.dev.sant.user_api.dtos;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class UserMessage {

	private String name;
	private String username;
	private String email;
	private LocalDateTime createdAt;
	
}
