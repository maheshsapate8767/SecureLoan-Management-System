	package com.toc.controllers;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.toc.DTO.AuthResponse;
import com.toc.DTO.LoginRequestDTO;
import com.toc.DTO.RegisterRequest;
import com.toc.Security.JwtServices;
import com.toc.entitys.Role;
import com.toc.entitys.User;
import com.toc.repository.UserRepository;

@RestController
@RequestMapping("/auth")
public class AuthController {

	@Autowired
    private UserRepository repo;

    @Autowired
    private PasswordEncoder encoder;

    @Autowired
    private AuthenticationManager authManager;

    @Autowired
    private JwtServices jwtService;

    // REGISTER
    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest req) {

        User user = new User();
        user.setUsername(req.username);
        user.setPassword(encoder.encode(req.password));
        user.setRole(Role.valueOf(req.role));

        repo.save(user);
        return "User Registered Successfully";
    }

    // LOGIN
    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequestDTO req) {

        authManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                req.username, req.password)
        );

        User user = repo.findByUsername(req.username).get();

        String token = jwtService.generateToken(
                user.getUsername(),
                user.getRole().name());

        return new AuthResponse(token);
    }
}
