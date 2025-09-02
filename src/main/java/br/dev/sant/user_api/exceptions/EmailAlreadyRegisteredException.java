package br.dev.sant.user_api.exceptions;

@SuppressWarnings("serial")
public class EmailAlreadyRegisteredException extends RuntimeException {

	// Atributo para armazenar o valor do email inválido.
	private String email;

	// Método construtor para receber o email inválido
	public EmailAlreadyRegisteredException(String email) {
		this.email = email;
	}

	/*
	 * Método para retornar a mensagem de erro
	 */
	@Override
	public String getMessage() {
		return "O email " + email + " já está cadastrado.";
	}
}
