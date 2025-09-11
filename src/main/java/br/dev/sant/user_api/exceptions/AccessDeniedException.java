package br.dev.sant.user_api.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@SuppressWarnings("serial")
@ResponseStatus(HttpStatus.UNAUTHORIZED)
public class AccessDeniedException extends RuntimeException {

	@Override
	public String getMessage() {
		return "Acesso negado. Usuário inválido";
	}
	
}
