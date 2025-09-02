package br.dev.sant.user_api.interfaces;

import br.dev.sant.user_api.dtos.AuthenticateUserRequest;
import br.dev.sant.user_api.dtos.AuthenticateUserResponse;
import br.dev.sant.user_api.dtos.CreateUserRequest;
import br.dev.sant.user_api.dtos.CreateUserResponse;

public interface UserService {

	CreateUserResponse createUser(CreateUserRequest request);
	
	AuthenticateUserResponse authenticateUser(AuthenticateUserRequest request);
	
}
