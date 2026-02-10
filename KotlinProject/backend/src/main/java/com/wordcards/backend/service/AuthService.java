package com.wordcards.backend.service;

import com.wordcards.backend.dto.AuthResponse;
import com.wordcards.backend.model.User;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class AuthService {

    private final AtomicLong nextUserId = new AtomicLong(1);
    private final Map<String, User> usersByEmail = new ConcurrentHashMap<>();
    private final Map<String, Long> tokenToUserId = new ConcurrentHashMap<>();

    public AuthResponse register(String email, String password, String displayName) {
        if (email == null || email.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Email required");
        }
        if (password == null || password.length() < 6) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Password at least 6 characters");
        }
        String normalizedEmail = email.trim().toLowerCase();
        if (usersByEmail.containsKey(normalizedEmail)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already registered");
        }
        Long id = nextUserId.getAndIncrement();
        String hash = hashPassword(password);
        User user = new User(id, normalizedEmail, hash);
        usersByEmail.put(normalizedEmail, user);
        String token = UUID.randomUUID().toString();
        tokenToUserId.put(token, id);
        return new AuthResponse(token, id, normalizedEmail);
    }

    public AuthResponse login(String email, String password) {
        if (email == null || password == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Email and password required");
        }
        String normalizedEmail = email.trim().toLowerCase();
        User user = usersByEmail.get(normalizedEmail);
        if (user == null || !user.getPasswordHash().equals(hashPassword(password))) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid email or password");
        }
        String token = UUID.randomUUID().toString();
        tokenToUserId.put(token, user.getId());
        return new AuthResponse(token, user.getId(), normalizedEmail);
    }

    public Optional<Long> getUserIdByToken(String token) {
        if (token == null || token.isBlank()) return Optional.empty();
        String t = token.startsWith("Bearer ") ? token.substring(7).trim() : token.trim();
        return Optional.ofNullable(tokenToUserId.get(t));
    }

    private static String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(password.getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(hash);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }
}
