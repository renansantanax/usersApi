package br.dev.sant.user_api.handlers;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import br.dev.sant.user_api.exceptions.AccessDeniedException;
import br.dev.sant.user_api.exceptions.EmailAlreadyRegisteredException;
import br.dev.sant.user_api.exceptions.UsernameAlreadyRegisteredException;

@ControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, Object>> handleValidationException(
			MethodArgumentNotValidException exception,
			WebRequest request
			) {
		
		var erros = exception.getBindingResult()
			.getFieldErrors()
			.stream()
			.map(error -> "Campo: '" + error.getField() 
+ "' : " + error.getDefaultMessage())
			.collect(Collectors.toList());
		
		var body = new HashMap<String, Object>();
		body.put("status", HttpStatus.BAD_REQUEST.value());
		body.put("erros", erros);
		
		return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(EmailAlreadyRegisteredException.class)
	public ResponseEntity<Map<String, Object>> handleEmailAlreadyRegisteredException(
			EmailAlreadyRegisteredException exception,
			WebRequest request
			) {
				
		var body = new HashMap<String, Object>();
		body.put("status", HttpStatus.BAD_REQUEST.value());
		body.put("erro", exception.getMessage());
		
		return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
	}	
	
	@ExceptionHandler(UsernameAlreadyRegisteredException.class)
	public ResponseEntity<Map<String, Object>> handleUsernameAlreadyRegisteredException(
			UsernameAlreadyRegisteredException exception,
			WebRequest request
			) {
				
		var body = new HashMap<String, Object>();
		body.put("status", HttpStatus.BAD_REQUEST.value());
		body.put("erro", exception.getMessage());
		
		return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
	}	
	
	
	
	@ExceptionHandler(AccessDeniedException.class)
	public ResponseEntity<Map<String, Object>> handleAccessDeniedException(
			AccessDeniedException exception,
			WebRequest request
			) {
				
		var body = new HashMap<String, Object>();
		body.put("status", HttpStatus.UNAUTHORIZED.value());
		body.put("erro", exception.getMessage());
		
		return new ResponseEntity<>(body, HttpStatus.UNAUTHORIZED);
	}
}
