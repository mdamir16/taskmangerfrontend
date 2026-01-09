package com.spring.simpleTaskManager.controller;

import com.spring.simpleTaskManager.DTOLayer.JwtResponse;
import com.spring.simpleTaskManager.DTOLayer.LoginRequest;
import com.spring.simpleTaskManager.DTOLayer.RegisterRequest;
import com.spring.simpleTaskManager.Entity.User;
import com.spring.simpleTaskManager.Repository.UserRepository;
import com.spring.simpleTaskManager.security.JwtUtils;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserRepository repo;
    private final PasswordEncoder enc;
    private final AuthenticationManager am;
    private final JwtUtils jwt;

    public AuthController(UserRepository r, PasswordEncoder e, AuthenticationManager a, JwtUtils j){
        this.repo=r; this.enc=e; this.am=a; this.jwt=j;
    }

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest req){
        if(repo.existsByUsername(req.getUsername())) return "Username exists!";
        User u=new User();
        u.setUsername(req.getUsername());
        u.setEmail(req.getEmail());
        u.setPassword(enc.encode(req.getPassword()));
        u.setRoles("USER");
        repo.save(u);
        return "Registered!";
    }

    @PostMapping("/login")
    public JwtResponse login(@RequestBody LoginRequest req){
        am.authenticate(new UsernamePasswordAuthenticationToken(req.getUsername(),req.getPassword()));
        return new JwtResponse(jwt.generateToken(req.getUsername()));
    }
}
