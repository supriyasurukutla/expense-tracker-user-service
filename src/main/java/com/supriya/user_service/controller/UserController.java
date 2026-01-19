package com.supriya.user_service.controller;

import com.supriya.user_service.dto.LoginRequest;
import com.supriya.user_service.dto.LoginResponse;
import com.supriya.user_service.dto.UserRegisterRequest;
import com.supriya.user_service.dto.UserResponse;
import com.supriya.user_service.service.UserService;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController   
@RequestMapping("/api/users") 
public class UserController {

	 private final UserService userService;

	    public UserController(UserService userService) {
	        this.userService = userService;
	    }

	    @PostMapping("/register")
	    public ResponseEntity<UserResponse> register(@RequestBody UserRegisterRequest request) {
	        return ResponseEntity.ok(userService.register(request));
	    }
	    
	    @PostMapping("/login")
	    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
	    	return ResponseEntity.ok(userService.login(request));
	    }

	    @GetMapping("/id/{id}")
	    public ResponseEntity<UserResponse> getUser(@PathVariable Long id) {
	        return ResponseEntity.ok(userService.getUserById(id));
	    }
	    
	    @PreAuthorize("hasRole('ADMIN')")
	    @GetMapping("/all")
	    public ResponseEntity<List<UserResponse>> getAllUsers() {
	        return ResponseEntity.ok(userService.getAllUsers());
	    }
}
