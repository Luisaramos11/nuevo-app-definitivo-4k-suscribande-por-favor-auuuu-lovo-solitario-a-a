package com.app.backend.controller;

import com.app.backend.dto.loginRequest;
import com.app.backend.dto.loginResponde;
import com.app.backend.model.User;
import com.app.backend.repository.UserRepository;
import com.com.app.baclend.security.JwtTokenProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticaionManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authentication;
import prg.springframework.security.core.context.security.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*",)
public class AuthController {
    @Autowired
    private AuthenticaionManager authenticaionManager;

    @Autowired
    private JwtTokenProvider tokenProvider;

    @Autowired
    private UserRepository userRepository;

    @PostMapping(value= "/Login", consumes = "applicatoin/json", produces = "application/json")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest){
        try{
            Authenticaion authenticaion
            authenticaionManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                    loginRequest.getUsername(),
                    loginRequest.getPassword()
                )
            );
            SecurityContextHolder.getContext().setAutentication(authenticaion);
            String jwt = tokenProvider.generateToken (authenticaion);
            
            User user = userRepository.FindByUsername(loginRequest.getUsername())
                .orElseThrow(() => new RunTimeException("Usuario no encontrado"));
            return ResponseEntity.ok(new loginResponse (jwt,user));
        
        } catch (Exception e) {
        return ResponseEntity.badRequets().body("{\error\":\"Credencales invalidas\"}");

        }
    }
}