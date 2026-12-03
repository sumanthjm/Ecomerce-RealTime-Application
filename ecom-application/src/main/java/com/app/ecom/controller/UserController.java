package com.app.ecom.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.ecom.dto.UserRequest;
import com.app.ecom.dto.UserResponse;
import com.app.ecom.model.User;
import com.app.ecom.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserController {

	private final UserService userService;
//------------------------------------------------------------------------------------
	@GetMapping
//	@RequestMapping(value = "/api/users", method = RequestMethod.GET)
	public ResponseEntity<List<UserResponse>> getAllUsers() {

		return new ResponseEntity<>(userService.fetchAllUsers(), HttpStatus.OK);
//		return ResponseEntity.ok(userService.fetchAllUsers());
	}
//------------------------------------------------------------------------------------

	@GetMapping("/{id}")
	public ResponseEntity<UserResponse> getUsers(@PathVariable Long id) {
//		Optional<User> user = userService.fetchUser(id);
//		if (user == null) {
//			return ResponseEntity.notFound().build();
//		}
//		return ResponseEntity.ok(user);

		return userService.fetchUser(id)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}
//------------------------------------------------------------------------------------

	@PostMapping
	public ResponseEntity<String> createUser(@RequestBody UserRequest userRequest) {
		userService.addUser(userRequest);
		return ResponseEntity.ok("User created successfully");
	}
//------------------------------------------------------------------------------------
	
	@PutMapping("/{id}")
	public ResponseEntity<String> updateUser(@PathVariable Long id, 
										@RequestBody UserRequest updateUserRequest) {
		boolean updated = userService.updateUser(id, updateUserRequest);
		if (updated) {
			return ResponseEntity.ok("User Updated successfully");
		} else {
			return ResponseEntity.notFound().build();
		}
	}
}
//------------------------------------------------------------------------------------


































































