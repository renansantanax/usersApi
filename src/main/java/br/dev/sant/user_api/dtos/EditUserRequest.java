package br.dev.sant.user_api.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class EditUserRequest {

	@Size(min = 3, max = 100, message = "O nome deve ter entre 3 e 100 caracteres.")
	private String name;

	@Size(min = 3, max = 50, message = "O username deve ter entre 3 e 50 caracteres")
	private String username;

	@Email(message = "Informe um endereço de email válido.")
	private String email;

	@Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$", message = "A senha deve ter no mínimo 8 caracteres, com pelo menos uma letra maiúscula, uma letra minúscula, um número e um caractere especial.")
	private String password;

}