package com.anka.SupportTicketApplication.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.anka.SupportTicketApplication.config.JwtUtil;
import com.anka.SupportTicketApplication.exception.UnauthorizedException;
import com.anka.SupportTicketApplication.model.Role;
import com.anka.SupportTicketApplication.model.User;
import com.anka.SupportTicketApplication.repository.UserRepository;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    public User register(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole(Role.USER);
        return userRepository.save(user);
    }

    public String login(String email, String password) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UnauthorizedException("Invalid email"));
        
        System.out.println("RAW PASSWORD: " + password);
        System.out.println("DB PASSWORD: " + user.getPassword());

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new UnauthorizedException("Invalid password");
        }

        return jwtUtil.generateToken(
                user.getId(),
                user.getRole().name()
        );
    }

}
