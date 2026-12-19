package com.therealhuman.dev.trowhere.service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.Optional;
import javax.crypto.SecretKey;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.therealhuman.dev.trowhere.entity.User;
import com.therealhuman.dev.trowhere.repository.UserRepository;
import io.jsonwebtoken.Jwts;

@Service
public class AuthenticationService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthenticationService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Optional<User> login(String username, String password) {
        User user = userRepository.findUserByUsername(username);
        // Check user exists
        if (user == null) {
            return null;
        }
        // Check password match with hash password
        if (!passwordEncoder.matches(password, user.getHashPassword())) {
            return null;
        }
        String token = generateToken(username);
        return Optional.ofNullable(user);
    }

    private String generateToken(String username) {
        SecretKey secretKey = Jwts.SIG.HS512.key().build();
        return Jwts.builder().issuer("therealhuman.com").subject(username).claim("custom", "Custom")
                .issuedAt(new Date()).expiration(Date.from(Instant.now().plus(1, ChronoUnit.HOURS)))
                .signWith(secretKey).compact();
    }
}
