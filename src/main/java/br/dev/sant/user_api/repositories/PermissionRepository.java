package br.dev.sant.user_api.repositories;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.dev.sant.user_api.entities.Permission;

@Repository
public interface PermissionRepository extends JpaRepository<Permission, UUID>{

	
	
}
