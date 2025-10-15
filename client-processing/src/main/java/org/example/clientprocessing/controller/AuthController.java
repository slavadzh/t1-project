package org.example.clientprocessing.controller;


import org.example.clientprocessing.dto.UserDTO;
import org.example.clientprocessing.entity.User;
import org.example.clientprocessing.security.JwtUtil;
import org.example.clientprocessing.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authenticationManager;

    public AuthController(UserService userService, JwtUtil jwtUtil, AuthenticationManager authenticationManager) {
        this.userService = userService;
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/regist")
    public Map<String, String> registerProfile(@RequestBody UserDTO userDTO, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return Map.of("error", bindingResult.getFieldError().getDefaultMessage());
        }
        userService.save(userDTO);
        String token = jwtUtil.generateToken(userDTO.getLogin(), userDTO.getRole());
        return Map.of("jwt-token", token);
    }

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody UserDTO userDTO, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return Map.of("error", bindingResult.getFieldError().getDefaultMessage());
        }
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                userDTO.getLogin(), userDTO.getPassword()
        ));
        String token = jwtUtil.generateToken(userDTO.getLogin(), userDTO.getRole());
        return Map.of("jwt-token", token);
    }
}
