package br.dev.sant.user_api.interfaces;

import java.util.UUID;

import br.dev.sant.user_api.dtos.AuthenticateUserRequest;
import br.dev.sant.user_api.dtos.AuthenticateUserResponse;
import br.dev.sant.user_api.dtos.CreateUserRequest;
import br.dev.sant.user_api.dtos.CreateUserResponse;
import br.dev.sant.user_api.dtos.EditUserRequest;
import br.dev.sant.user_api.dtos.EditUserResponse;

public interface UserService {

	CreateUserResponse createUser(CreateUserRequest request);
	
	EditUserResponse editUser(UUID id, EditUserRequest request);
	
	AuthenticateUserResponse authenticateUser(AuthenticateUserRequest request);
	
}
