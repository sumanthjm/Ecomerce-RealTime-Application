package com.app.ecom.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.app.ecom.dto.AddressDto;
import com.app.ecom.dto.UserRequest;
import com.app.ecom.dto.UserResponse;
import com.app.ecom.model.Address;
import com.app.ecom.model.User;
import com.app.ecom.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
	private final UserRepository userRepository;
//	private List<User> userList = new ArrayList<>();
//	private Long nextId = 1L;

//---------------------------------------------------------------------------
	public List<UserResponse> fetchAllUsers() {
		return userRepository.findAll().stream()
				.map(this::mapToUserResponse)
				.collect(Collectors.toList());
	}
//---------------------------------------------------------------------------
	public void addUser(UserRequest userRequest) {
		User user = new User();
		updateUserFromRequest(user, userRequest);
//		user.setId(nextId++);
//		userList.add(user);
		userRepository.save(user);
	}

//---------------------------------------------------------------------------

	public Optional<UserResponse> fetchUser(Long id) {
		// TODO Auto-generated method stub
		return userRepository.findById(id)
				.map(this::mapToUserResponse);
	}
//---------------------------------------------------------------------------

	public boolean updateUser(Long id, UserRequest updatedUserRequest) {
		return userRepository.findById(id).
				map(existingUser -> {
					updateUserFromRequest(existingUser, updatedUserRequest);
					userRepository.save(existingUser);
					return true;
		}).orElse(false);
	}
//---------------------------------------------------------------------------
	
	private void updateUserFromRequest(User user, UserRequest userRequest) {
		// TODO Auto-generated method stub
		user.setFirstName(userRequest.getFirstName());
		user.setLastName(userRequest.getLastName());
		user.setEmail(userRequest.getEmail());
		user.setPhone(userRequest.getPhone());
		if (userRequest.getAddress() != null) {
			Address address = new Address();
			address.setStreet(userRequest.getAddress().getStreet());
			address.setCity(userRequest.getAddress().getCity());
			address.setState(userRequest.getAddress().getState());
			address.setZipCode(userRequest.getAddress().getZipCode());
			address.setCountry(userRequest.getAddress().getCountry());
			
			user.setAddress(address);
		}
		
		
	}
//---------------------------------------------------------------------------
	
	
	private UserResponse mapToUserResponse(User user) {
		UserResponse response = new UserResponse();
		response.setId(user.getId());
		response.setFirstName(user.getFirstName());
		response.setLastName(user.getLastName());
		response.setEmail(user.getEmail());
		response.setPhone(user.getPhone());
		response.setRole(user.getRole().name());
		
		if (user.getAddress() != null) {
			AddressDto addressDto = new AddressDto();
			addressDto.setStreet(user.getAddress().getStreet());
			addressDto.setCity(user.getAddress().getCity());
			addressDto.setState(user.getAddress().getState());
			addressDto.setZipCode(user.getAddress().getZipCode());
			response.setAddress(addressDto);
		}
		return response;
	}
}
//---------------------------------------------------------------------------


















































