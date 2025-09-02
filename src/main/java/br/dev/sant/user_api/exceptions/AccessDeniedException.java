package br.dev.sant.user_api.exceptions;

@SuppressWarnings("serial")
public class AccessDeniedException extends RuntimeException {

	@Override
	public String getMessage() {
		return "Acesso negado. Usuário inválido";
	}
	
}
