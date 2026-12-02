package com.app.ecom;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class UserController {

	private final UserService userService;

	@GetMapping("/api/users")
	public ResponseEntity<List<User>> getAllUsers() {

		return new ResponseEntity<>(userService.fetchAllUsers(), HttpStatus.OK);
//		return ResponseEntity.ok(userService.fetchAllUsers());
	}

	@GetMapping("/api/users/{id}")
	public ResponseEntity<User> getUsers(@PathVariable Long id) {
//		Optional<User> user = userService.fetchUser(id);
//		if (user == null) {
//			return ResponseEntity.notFound().build();
//		}
//		return ResponseEntity.ok(user);

		return userService.fetchUser(id)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	@PostMapping("/api/users")
	public ResponseEntity<String> createUser(@RequestBody User user) {
		userService.addUser(user);
		return ResponseEntity.ok("User created successfully");
	}
	
	@PutMapping("/api/users/{id}")
	public ResponseEntity<String> updateUser(@PathVariable Long id, 
										@RequestBody User updatedUser) {
		boolean updated = userService.updateUser(id, updatedUser);
		if (updated) {
			return ResponseEntity.ok("User Updated successfully");
		} else {
			return ResponseEntity.notFound().build();
		}
	}
}
