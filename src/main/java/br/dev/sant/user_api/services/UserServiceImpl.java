package br.dev.sant.user_api.services;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.dev.sant.user_api.components.CryptoComponent;
import br.dev.sant.user_api.components.JwtTokenComponent;
import br.dev.sant.user_api.components.RabbitMQProducerComponent;
import br.dev.sant.user_api.dtos.AuthenticateUserRequest;
import br.dev.sant.user_api.dtos.AuthenticateUserResponse;
import br.dev.sant.user_api.dtos.CreateUserRequest;
import br.dev.sant.user_api.dtos.CreateUserResponse;
import br.dev.sant.user_api.dtos.EditUserRequest;
import br.dev.sant.user_api.dtos.EditUserResponse;
import br.dev.sant.user_api.dtos.UserMessage;
import br.dev.sant.user_api.entities.User;
import br.dev.sant.user_api.exceptions.AccessDeniedException;
import br.dev.sant.user_api.exceptions.EmailAlreadyRegisteredException;
import br.dev.sant.user_api.exceptions.UsernameAlreadyRegisteredException;
import br.dev.sant.user_api.interfaces.UserService;
import br.dev.sant.user_api.repositories.RoleRepository;
import br.dev.sant.user_api.repositories.UserRepository;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	UserRepository userRepository;
	@Autowired
	RoleRepository roleRepository;

	@Autowired
	CryptoComponent cryptoComponent;
	@Autowired
	JwtTokenComponent jwtTokenComponent;
	@Autowired
	RabbitMQProducerComponent mqProducerComponent;

	@Override
	public CreateUserResponse createUser(CreateUserRequest request) {

		if (userRepository.existsByUsername(request.getUsername()))
			throw new UsernameAlreadyRegisteredException(request.getUsername());

		if (userRepository.existsByEmail(request.getEmail()))
			throw new EmailAlreadyRegisteredException(request.getEmail());

		var user = new User();

		user.setName(request.getName());
		user.setUsername(request.getUsername());
		user.setEmail(request.getEmail());
		user.setRole(roleRepository.findByName("User"));
		user.setPassword(cryptoComponent.getSHA256(request.getPassword()));

		userRepository.save(user);

		var userMessage = new UserMessage();
		userMessage.setName(user.getName());
		userMessage.setUsername(user.getUsername());
		userMessage.setEmail(user.getEmail());
		userMessage.setCreatedAt(LocalDateTime.now());

		mqProducerComponent.send(userMessage);

		var response = new CreateUserResponse();

		response.setId(user.getId());
		response.setName(user.getName());
		response.setUsername(user.getUsername());
		response.setEmail(user.getEmail());
		response.setRole(user.getRole().getName());
		response.setCreatedAt(LocalDateTime.now());

		return response;

	}

	@Override
	public AuthenticateUserResponse authenticateUser(AuthenticateUserRequest request) {

		String login = request.getLogin();

		var user = userRepository.findByEmailOrUsername(login, cryptoComponent.getSHA256(request.getPassword()));

		if (user == null)
			throw new AccessDeniedException();

		var response = new AuthenticateUserResponse();

		response.setId(user.getId());
		response.setName(user.getName());
		response.setUsername(user.getUsername());
		response.setAccessedAt(LocalDateTime.now());
		response.setRole(user.getRole().getName());

		response.setAccessToken(jwtTokenComponent.generateToken(user.getEmail(), user.getRole().getName()));

		response.setExpiresAt(
				jwtTokenComponent.getExpirationDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime());

		return response;

	}

	@Override
	public EditUserResponse editUser(UUID id, EditUserRequest request) {

	    var user = userRepository.findById(id)
	            .orElseThrow(AccessDeniedException::new);

	    // validações
	    validateUsername(request.getUsername(), user.getUsername());
	    validateEmail(request.getEmail(), user.getEmail());

	    // atualizações condicionais
	    user.setName(request.getName());
	    user.setUsername(request.getUsername());

	    if (hasText(request.getEmail())) {
	        user.setEmail(request.getEmail());
	    }

	    if (hasText(request.getPassword())) {
	        user.setPassword(cryptoComponent.getSHA256(request.getPassword()));
	    }

	    userRepository.save(user);

	    // resposta
	    var response = new EditUserResponse();
	    response.setId(user.getId());
	    response.setName(user.getName());
	    response.setUsername(user.getUsername());
	    response.setEmail(user.getEmail());

	    return response;
	}

	
	private void validateUsername(String newUsername, String currentUsername) {
	    if (!newUsername.equals(currentUsername) && userRepository.existsByUsername(newUsername)) {
	        throw new UsernameAlreadyRegisteredException(newUsername);
	    }
	}

	private void validateEmail(String newEmail, String currentEmail) {
	    if (hasText(newEmail) && !newEmail.equals(currentEmail) && userRepository.existsByEmail(newEmail)) {
	        throw new EmailAlreadyRegisteredException(newEmail);
	    }
	}

	private boolean hasText(String value) {
	    return value != null && !value.isBlank();
	}
	
}
