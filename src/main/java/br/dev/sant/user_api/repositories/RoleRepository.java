package br.dev.sant.user_api.repositories;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import br.dev.sant.user_api.entities.Role;

@Repository
public interface RoleRepository extends JpaRepository<Role, UUID> {

	@Query("""
			SELECT r FROM Role r
			WHERE r.name = :name
			""")
	Role findByName(@Param("name") String name);

	@Query("""
			SELECT COUNT(r) > 0
			FROM Role r
			WHERE r.name = :name
			""")
	boolean existsByName(@Param("name") String name);

}
