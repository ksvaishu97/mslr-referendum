package com.mslr.service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.mslr.config.JwtUtil;
import com.mslr.dto.RegisterRequest;
import com.mslr.model.SccCode;
import com.mslr.model.User;
import com.mslr.repository.SccCodeRepository;
import com.mslr.repository.UserRepository;

import com.mslr.config.JwtUtil;
import com.mslr.model.User;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final SccCodeRepository sccCodeRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public AuthService(UserRepository userRepository,
            SccCodeRepository sccCodeRepository) {
        this.userRepository = userRepository;
        this.sccCodeRepository = sccCodeRepository;
    }

    public void register(RegisterRequest request) {

        if (userRepository.findByEmail(request.email).isPresent()) {
            throw new RuntimeException("Email already registered");
        }

        SccCode scc = sccCodeRepository.findByCode(request.sccCode)
                .orElseThrow(() -> new RuntimeException("Invalid SCC code"));

        if (scc.isUsed()) {
            throw new RuntimeException("SCC code already used");
        }

        User user = new User();
        user.setFullName(request.fullName);
        user.setEmail(request.email);
        user.setPassword(passwordEncoder.encode(request.password));
        user.setDateOfBirth(request.dateOfBirth);
        user.setRole("VOTER");
        user.setSccCode(scc);

        scc.setUsed(true);

        userRepository.save(user);
        sccCodeRepository.save(scc);
    }

    public String login(String email, String password) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));

        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        if (!encoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        return JwtUtil.generateToken(user.getEmail(), user.getRole());
    }
}
