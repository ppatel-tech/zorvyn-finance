package com.zorvyn.finance.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.zorvyn.finance.entity.Role;
import com.zorvyn.finance.entity.User;
import com.zorvyn.finance.repository.UserRepository;

/**
 * Seeds the database with a default admin user on first startup.
 * This way there's always at least one user who can log in and manage others.
 */
@Component
public class DataInitializer implements CommandLineRunner {

	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;

	public DataInitializer(UserRepository userRepository, PasswordEncoder passwordEncoder) {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
	}

	@Override
	public void run(String... args) {
		// only seed if no admin exists yet
		if (userRepository.findByEmail("admin@zorvyn.com").isEmpty()) {
			User admin = new User();
			admin.setName("Admin");
			admin.setEmail("admin@zorvyn.com");
			admin.setPassword(passwordEncoder.encode("admin123"));
			admin.setRole(Role.ADMIN);
			admin.setActive(true);
			userRepository.save(admin);

			System.out.println(">> Default admin user created (admin@zorvyn.com / admin123)");
		}
	}
}
