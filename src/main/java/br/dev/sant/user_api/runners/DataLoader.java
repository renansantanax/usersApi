package br.dev.sant.user_api.runners;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Service;

import br.dev.sant.user_api.entities.Role;
import br.dev.sant.user_api.repositories.RoleRepository;

@Service
public class DataLoader implements ApplicationRunner {

	@Autowired
	RoleRepository roleRepository;

	@Override
	public void run(ApplicationArguments args) throws Exception {

		if (!roleRepository.existsByName("Admin")) {
			var role = new Role();
			role.setName("Admin");
			roleRepository.save(role);
		}
		
		if(!roleRepository.existsByName("Operator")) {
			var role = new Role();
			role.setName("Operator");
			roleRepository.save(role);
		}

	}
}
