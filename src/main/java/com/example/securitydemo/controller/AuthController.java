package com.example.securitydemo.controller;

import com.example.securitydemo.entity.User;
import com.example.securitydemo.repository.UserRepository;
import com.example.securitydemo.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/register")
    public String register(@RequestBody User user){

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);
        return "user registered successfully";
    }

    @PostMapping("/login")
    public String login(@RequestBody User user){

        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            user.getUsername(),
                            user.getPassword()
                    )
            );
        } catch (Exception e) {
            return "Invalid Credentials!";
        }
        return jwtUtil.generateToken(user.getUsername());
    }

}

//Frontend → /auth/login
//↓
//AuthenticationManager
//↓
//CustomUserDetailsService
//↓
//PasswordEncoder matches password
//↓
//Success
//↓
//Generate JWT
//↓
//Return token
//    / /////////////////////////////////////////////////////////////
//Register:
//
//Create user
//
//Encrypt password
//
//Save in DB
//
//Login:
//
//Authenticate credentials
//
//Generate token
//
//Return token
//
//Different responsibilities.

//"AuthenticationManager handles the authentication process. It validates username and password by calling " +
//        "UserDetailsService and comparing passwords using PasswordEncoder."

//"For security reasons. We never store plain passwords. BCrypt hashing ensures password is stored securely " +
//        "in the database."

//"After successful authentication, a JWT token is generated and returned to the client. The client uses this " +
//        "token for accessing protected APIs."