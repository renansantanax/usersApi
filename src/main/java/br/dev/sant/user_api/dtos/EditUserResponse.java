package br.dev.sant.user_api.dtos;

import java.util.UUID;

import lombok.Data;

@Data
public class EditUserResponse {
	
	private UUID id;
	private String name;
	private String username;
	private String email;
}
