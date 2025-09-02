package br.dev.sant.user_api.repositories;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import br.dev.sant.user_api.entities.User;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {

	@Query("""
			SELECT COUNT(u) > 0
			FROM User u
			WHERE u.email = :email
			""")
	boolean existsByEmail(
			@Param("email") String email
			);
	
	@Query("""
			SELECT COUNT(u) > 0
			FROM User u
			WHERE u.username = :username
			""")
	boolean existsByUsername(
			@Param("username") String username
			);
	
	@Query("""
		       SELECT u FROM User u
		       JOIN FETCH u.role
		       WHERE (u.email = :login OR u.username = :login)
		         AND u.password = :password
		       """)
		User findByEmailOrUsername(
		        @Param("login") String login,
		        @Param("password") String password
		);
	
}
