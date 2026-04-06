package com.zorvyn.finance.service;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.zorvyn.finance.entity.User;
import com.zorvyn.finance.repository.UserRepository;

@Service
public class UserService {

	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;

	public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
	}

	// create user - hash the password before saving
	public User createUser(User user) {
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		return userRepository.save(user);
	}

	// get all users
	public List<User> getAllUsers() {
		return userRepository.findAll();
	}

	// get user by id
	public User getUserById(Long id) {
		return userRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("User not found with id: " + id));
	}

	// update user
	public User updateUser(Long id, User updatedUser) {
		User user = getUserById(id);

		user.setName(updatedUser.getName());
		user.setEmail(updatedUser.getEmail());
		user.setRole(updatedUser.getRole());
		user.setActive(updatedUser.isActive());

		// only re-hash if a new password was provided
		if (updatedUser.getPassword() != null && !updatedUser.getPassword().isBlank()) {
			user.setPassword(passwordEncoder.encode(updatedUser.getPassword()));
		}

		return userRepository.save(user);
	}

	// delete user
	public void deleteUser(Long id) {
		if (!userRepository.existsById(id)) {
			throw new RuntimeException("User not found with id: " + id);
		}
		userRepository.deleteById(id);
	}
}
