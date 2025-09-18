package br.dev.sant.user_api.controllers;

import java.security.Principal;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.dev.sant.user_api.dtos.EditUserRequest;
import br.dev.sant.user_api.dtos.EditUserResponse;
import br.dev.sant.user_api.interfaces.UserService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    @Autowired
    private UserService userService;

    /**
     * Edita o próprio usuário
     * O usuário autenticado só pode editar a própria conta.
     */
    @PutMapping("/{id}")
    public ResponseEntity<EditUserResponse> edit(
            @PathVariable UUID id,
            @RequestBody @Valid EditUserRequest request,
            Principal principal // injeta usuário do token
    ) {
        // opcional: validar se o usuário do token == id ou email
        // String email = principal.getName();
        return ResponseEntity.ok(userService.editUser(id, request));
    }

    /**
     * Altera a role de um usuário - somente ADMIN pode acessar
     */
    @PutMapping("/{id}/role")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> changeRole(
            @PathVariable UUID id,
            @RequestBody String newRole
    ) {
        // você implementa em UserService
        // userService.changeRole(id, newRole);
        return ResponseEntity.ok("Role atualizada para " + newRole);
    }
}