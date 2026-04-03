//package com.fitness.userservice.controller;
//
//import com.fitness.userservice.dto.AuthRequest;
//import com.fitness.userservice.model.User;
//import com.fitness.userservice.service.AuthService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.Authentication;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("/api/auth")
//public class AuthController {
//
//    @Autowired
//    private AuthService service;
//
//    @Autowired
//    private AuthenticationManager authenticationManager;
//
//    @PostMapping("/register")
//    public User addNewUser(@RequestBody User user) {
//        return service.saveUser(user);
//    }
//
//    @PostMapping("/login")
//    public String getToken(@RequestBody AuthRequest authRequest) {
//        Authentication authenticate = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(authRequest.getEmail(), authRequest.getPassword()));
//        if (authenticate.isAuthenticated()) {
//            return service.generateToken(authRequest.getEmail());
//        } else {
//            throw new RuntimeException("Invalid access");
//        }
//    }
//
//    @GetMapping("/validate")
//    public String validateToken(@RequestParam("token") String token) {
//        service.validateToken(token);
//        return "Token is valid";
//    }
//}
//
////@RestController
////@RequestMapping("/api/users")
////@AllArgsConstructor
////public class AuthController {
////
////    private final AuthService userService;
////
////    @GetMapping("/{userId}")
////    public ResponseEntity<UserResponse> getUserProfile(@PathVariable String userId) {
////        System.out.println("this is from userService userId");
////        return ResponseEntity.ok(userService.getUserProfile(userId));
////    }
////
////    @GetMapping("/{userId}/validate")
////    public ResponseEntity<Boolean> validateUser(@PathVariable String userId) {
////        return ResponseEntity.ok(userService.existByUserId(userId));
////    }
////
////    @PostMapping("/register")
////    public ResponseEntity<UserResponse> register(@Valid @RequestBody RegisterRequest request) {
////        return ResponseEntity.ok(userService.register(request));
////    }
////
////    // UPDATED login method
////    @PostMapping("/login")
////    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
////        try {
////            JwtResponse response = userService.authenticate(request.getEmail(), request.getPassword());
////            return ResponseEntity.ok(response);
////        } catch (AuthenticationException e) {
////            // Catches bad credentials from AuthenticationManager
////            return ResponseEntity.badRequest().body("Invalid email or password");
////        } catch (Exception e) {
////            return ResponseEntity.internalServerError().body("An error occurred");
////        }
////    }
////
////    @GetMapping("/test")
////    public ResponseEntity<String> test(@RequestHeader("X-User-Email") String email) {
////        // This endpoint will fail unless you configure the Gateway to pass this header
////        // For standard security, it's better to get the user from the SecurityContext
////        // Principal principal = (Principal) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
////        // return ResponseEntity.ok("Authenticated user: " + principal.getName());
////        return ResponseEntity.ok("Authenticated user from header: " + email);
////    }
////
////    @GetMapping("/email/{email}")
////    public ResponseEntity<UserResponse> getUserByEmail(@PathVariable String email) {
////        System.out.println("this is the userService controller for email");
////        return ResponseEntity.ok(userService.getUserByEmail(email));
////    }
////}
////
//////    @PostMapping("/register")
//////    public ResponseEntity<UserResponse> register(@Valid @RequestBody RegisterRequest request){
//////        return ResponseEntity.ok(userService.register(request));
//////    }
////
//////    @PostMapping("/login")
//////    public ResponseEntity<UserResponse> login(@RequestBody RegisterRequest request) {
//////        UserResponse user = userService.authenticate(request.getEmail(), request.getPassword());
//////
//////        if (user == null) {
//////            return ResponseEntity.badRequest().build();
//////        }
//////        return ResponseEntity.ok(user);
//////    }