package br.dev.sant.user_api.exceptions;

@SuppressWarnings("serial")
public class UsernameAlreadyRegisteredException extends RuntimeException {

	// Atributo para armazenar o valor do email inválido.
	private String username;

	// Método construtor para receber o email inválido
	public UsernameAlreadyRegisteredException(String username) {
		this.username = username;
	}

	/*
	 * Método para retornar a mensagem de erro
	 */
	@Override
	public String getMessage() {
		return "O username " + username + " já está cadastrado.";
	}
}
