package br.dev.sant.user_api;

import static org.assertj.core.api.Assertions.fail;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.javafaker.Faker;

import br.dev.sant.user_api.dtos.AuthenticateUserRequest;
import br.dev.sant.user_api.dtos.AuthenticateUserResponse;
import br.dev.sant.user_api.dtos.CreateUserRequest;
import br.dev.sant.user_api.dtos.CreateUserResponse;

@SpringBootTest
@AutoConfigureMockMvc
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class UserApiApplicationTests {

	@Autowired
	MockMvc mockMvc;
	@Autowired
	ObjectMapper mapper;

	private static String userEmail;
	private static String userPass;

	// Deve criar um usuário com sucesso
	@Test
	@Order(1)
	void shouldCreateUserSuccessfully() {

		try {

			var faker = new Faker();

			var request = new CreateUserRequest();

			request.setName(faker.name().fullName());
			request.setUsername(faker.name().username());
			request.setEmail(faker.internet().emailAddress());
			request.setPassword("Senha123@!");

			var result = mockMvc.perform(post("/api/v1/user/create").contentType("application/json")
					.content(mapper.writeValueAsString(request))).andExpect(status().isOk()).andReturn();

			var content = result.getResponse().getContentAsString(StandardCharsets.UTF_8);
			var response = mapper.readValue(content, CreateUserResponse.class);

			assertNotNull(response.getId());
			assertEquals(response.getName(), request.getName());
			assertEquals(response.getEmail(), request.getEmail());
			assertEquals(response.getRole(), "Operator");
			assertNotNull(response.getCreatedAt());

			userEmail = request.getEmail();
			userPass = request.getPassword();

		} catch (Exception e) {
			fail("Teste falhou: " + e.getMessage());
		}

	}

	// Deve retornar erro quando email já existe
	@Test
	@Order(2)
	void shouldReturnErrorWhenEmailAlreadyExists() {

		try {

			var faker = new Faker();

			var request = new CreateUserRequest();

			request.setName(faker.name().fullName());
			request.setUsername(faker.name().username());
			request.setEmail(userEmail);
			request.setPassword("Senha123@!");

			var result = mockMvc
					.perform(post("/api/v1/user/create").contentType("application/json")
							.content(mapper.writeValueAsString(request)))
					.andExpect(status().isBadRequest()).andReturn();

			var response = result.getResponse().getContentAsString(StandardCharsets.UTF_8);

			assertTrue(response.contains("O email " + userEmail + " já está cadastrado"));

		} catch (Exception e) {
			fail("Teste falhou: " + e.getMessage());
		}

	}

	// Deve autenticar usuario com sucesso
	@Test
	@Order(3)
	void shouldAuthenticateUserSuccessfully() {

		try {

			var request = new AuthenticateUserRequest();

			request.setLogin(userEmail);
			request.setPassword(userPass);

			var result = mockMvc
					.perform(post("/api/v1/user/authenticate").contentType("application/json").content(mapper.writeValueAsString(request)))
					.andExpect(status().isOk()).andReturn();

			var content = result.getResponse().getContentAsString(StandardCharsets.UTF_8);

			var response = mapper.readValue(content, AuthenticateUserResponse.class);

			assertNotNull(response.getId());
			assertNotNull(response.getName());
			assertNotNull(response.getId());
			assertNotNull(response.getId());
			assertNotNull(response.getId());
			assertNotNull(response.getId());

		} catch (Exception e) {
			fail("Teste falhou: " + e.getMessage());
		}

	}

	// Deve retornar acesso negado quando o usuário for invalido
	@Test
	@Order(4)
	void shouldReturnAccessDeniedWhenUserIsInvalid() {

		try {

			var faker = new Faker();

			var request = new AuthenticateUserRequest();

			request.setLogin(faker.internet().emailAddress());
			request.setPassword(faker.internet().password(8, 10));

			var result = mockMvc
					.perform(post("/api/v1/user/authenticate").contentType("application/json").content(mapper.writeValueAsString(request)))
					.andExpect(status().isUnauthorized()).andReturn();

			var response = result.getResponse().getContentAsString(StandardCharsets.UTF_8);

			assertTrue(response.contains("Acesso negado. Usuário inválido"));

		} catch (Exception e) {
			fail("Teste falhou: " + e.getMessage());
		}

	}

	@Test
	@Order(5)
	void shouldReturnErrorWhenPasswordAndFailure() {

		try {

			var faker = new Faker();

			var request = new CreateUserRequest();

			request.setName(faker.name().fullName());
			request.setUsername(faker.name().username());
			request.setEmail(faker.internet().emailAddress());
			request.setPassword("senha123");

			var result = mockMvc
					.perform(post("/api/v1/user/create").contentType("application/json")
							.content(mapper.writeValueAsString(request)))
					.andExpect(status().isBadRequest()).andReturn();

			var response = result.getResponse().getContentAsString(StandardCharsets.UTF_8);

			assertTrue(response.contains(
					"A senha deve ter no mínimo 8 caracteres, com pelo menos uma letra maiúscula, uma letra minúscula, um número e um caractere especial."));

		} catch (Exception e) {
			fail("Teste falhou: " + e.getMessage());
		}

	}

}
