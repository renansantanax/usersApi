package br.dev.sant.user_api.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class AuthenticateUserRequest {

    @NotBlank(message = "Informe o username ou email.")
	private String login;
    
    @NotBlank(message = "A senha é obrigatória.")
    @Size(min = 8, message = "A senha deve ter no mínimo 8 caracteres.")
	private String password;
	
}
