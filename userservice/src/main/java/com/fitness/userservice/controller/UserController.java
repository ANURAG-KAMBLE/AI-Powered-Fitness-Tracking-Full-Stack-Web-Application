package com.fitness.userservice.controller;


import com.fitness.userservice.UserRepository;
import com.fitness.userservice.dto.RegisterRequest;
import com.fitness.userservice.dto.UserDto;
import com.fitness.userservice.entity.User;
import com.fitness.userservice.services.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    private final UserService userService;

    public UserController(UserRepository userRepository, UserService userService) {
        this.userRepository = userRepository;
        this.userService = userService;

    }

    @PostMapping
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            return ResponseEntity.badRequest().body("Email already in use");
        }
        User u = new User();
        u.setEmail(request.getEmail());
        u.setPassword(passwordEncoder.encode(request.getPassword()));
        u.setFirstName(request.getFirstName());
        u.setLastName(request.getLastName());
        // 'role' defaults to USER as per your entity
        User saved = userRepository.save(u);

        return ResponseEntity.ok(toUserDto(saved));
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<?> findByEmail(@PathVariable String email) {
        Optional<User> uOpt = userRepository.findByEmail(email);
        if (uOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        User u = uOpt.get();
        UserDto dto = toUserDto(u);
        dto.setPassword(u.getPassword()); // Include hashed password for gateway validation

        return ResponseEntity.ok(dto);
    }

    @GetMapping("/test")
    public ResponseEntity<?> test(@RequestHeader(value = "X-User-Id", required = false) String userId) {
        return ResponseEntity.ok("Hello from USER-SERVICE. Called by: " + (userId == null ? "anonymous" : userId));
    }

    /**
     * Helper method to convert User entity to UserDto
     */
    private UserDto toUserDto(User u) {
        UserDto dto = new UserDto();
        // No conversion needed, ID is already a String!
        dto.setId(u.getId());
        dto.setEmail(u.getEmail());
        dto.setFirstName(u.getFirstName());
        dto.setLastName(u.getLastName());
        dto.setRole(u.getRole().name());
        return dto;
    }

    @GetMapping("/{userId}/validate")
    public ResponseEntity<Boolean> validateUser(@PathVariable String userId) {
        boolean exists = userService.existByUserId(userId);
        return ResponseEntity.ok(exists);

    }


}
