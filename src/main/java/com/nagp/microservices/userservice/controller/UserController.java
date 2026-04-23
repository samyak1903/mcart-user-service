package com.nagp.microservices.userservice.controller;

import com.nagp.microservices.userservice.entity.User;
import com.nagp.microservices.userservice.repository.UserRepository;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

	private final UserRepository userRepository;

	public UserController(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	// 1. GET User Profile
	@GetMapping("/profile")
	public User getProfile(@AuthenticationPrincipal Jwt jwt) {
		// Extract the unique user ID and details directly from the Cognito Token
		String cognitoId = jwt.getSubject();
		String email = jwt.getClaimAsString("email");

		// --- NEW: Extracting the fields Cognito just collected! ---
		String phone = jwt.getClaimAsString("phone_number");
		String gender = jwt.getClaimAsString("gender");

		// Look for the user in AWS RDS.
		// If they don't exist yet (first time logging in), create a new profile
		// using all the data Cognito gave us.
		return userRepository.findById(cognitoId).orElseGet(() -> {
			User newUser = new User();
			newUser.setCognitoSub(cognitoId);
			newUser.setEmail(email);
			newUser.setPhone(phone);   // Auto-populated!
			newUser.setGender(gender); // Auto-populated!
			return userRepository.save(newUser);
		});
	}

	// 2. UPDATE User Profile
	@PostMapping("/profile")
	public User updateProfile(@AuthenticationPrincipal Jwt jwt, @RequestBody User updatedProfile) {
		String cognitoId = jwt.getSubject();

		User existingUser = userRepository.findById(cognitoId).orElse(new User());

		// Update the fields (we omit email, phone, and gender here because Cognito manages them now)
		existingUser.setCognitoSub(cognitoId);
		existingUser.setFirstName(updatedProfile.getFirstName());
		existingUser.setLastName(updatedProfile.getLastName());
		existingUser.setShippingAddress(updatedProfile.getShippingAddress());
		existingUser.setCity(updatedProfile.getCity());
		existingUser.setCountry(updatedProfile.getCountry());

		return userRepository.save(existingUser);
	}
}
