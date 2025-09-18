package br.dev.sant.user_api.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.dev.sant.user_api.dtos.AuthenticateUserRequest;
import br.dev.sant.user_api.dtos.AuthenticateUserResponse;
import br.dev.sant.user_api.dtos.CreateUserRequest;
import br.dev.sant.user_api.dtos.CreateUserResponse;
import br.dev.sant.user_api.interfaces.UserService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {
	
	@Autowired UserService userService;

	@PostMapping("register")
	public ResponseEntity<CreateUserResponse> register(@RequestBody @Valid CreateUserRequest request) {
		return ResponseEntity.ok(userService.createUser(request));
	}
	
	@PostMapping("login")
	public ResponseEntity<AuthenticateUserResponse> login(@RequestBody @Valid AuthenticateUserRequest request) {
		return ResponseEntity.ok(userService.authenticateUser(request));
	}
	
}
