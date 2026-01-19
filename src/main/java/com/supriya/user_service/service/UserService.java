package com.supriya.user_service.service;


import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.supriya.user_service.entity.User;
import com.supriya.user_service.dto.LoginRequest;
import com.supriya.user_service.dto.LoginResponse;
import com.supriya.user_service.dto.UserRegisterRequest;
import com.supriya.user_service.dto.UserResponse;
import com.supriya.user_service.repository.UserRepository;
import com.supriya.user_service.security.JwtUtil;

@Service
public class UserService {

	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	private final JwtUtil jwtUtil;
	
	public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
		this.jwtUtil = jwtUtil;
	}
	
	public UserResponse register(UserRegisterRequest request) {
		
		 User user = User.builder()
	                .name(request.getName())
	                .email(request.getEmail())
	                .password(passwordEncoder.encode(request.getPassword())) 
	                .role("ROLE_USER")
	                .build();

	        User savedUser = userRepository.save(user);

	        return UserResponse.builder()
	                .id(savedUser.getId())
	                .email(savedUser.getEmail())
	                .name(savedUser.getName())
	                .build();
	}
	
	public LoginResponse login(LoginRequest request) {
		
		User user = userRepository.findByEmail(request.getEmail())
				.orElseThrow(() -> new RuntimeException("Invalid Credentials"));
		
		if(!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
			throw new RuntimeException("Invalid Credentails");
		}
		
		String token = jwtUtil.generateToken(user.getEmail(), user.getRole());
		
		return new LoginResponse(token);
	}

	public UserResponse getUserById(Long id) {
		
		 String loggedInEmail =
			        SecurityContextHolder.getContext()
			            .getAuthentication()
			            .getName();

		User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
		
		 if (!user.getEmail().equals(loggedInEmail)) {
		        throw new AccessDeniedException("You are not allowed to access this user");
		    }

		return UserResponse.builder()
				.id(user.getId())
				.email(user.getEmail())
				.name(user.getName())
				.build();
	}

	public List<UserResponse> getAllUsers() {
		
		List<User> users = userRepository.findAll();
		
		return users.stream()
	            .map(user -> UserResponse.builder()
	                    .id(user.getId())
	                    .email(user.getEmail())
	                    .name(user.getName())
	                    .build())
	            .collect(Collectors.toList());
	}
	
}
