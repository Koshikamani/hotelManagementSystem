package com.hb.hotelbooking.service;

import com.hb.hotelbooking.dto.AuthRequest;
import com.hb.hotelbooking.dto.AuthResponse;
import com.hb.hotelbooking.model.Role;
import com.hb.hotelbooking.model.User;
import com.hb.hotelbooking.repository.UserRepository;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;

import java.nio.charset.StandardCharsets;
import java.util.Date;

@Service
public class AuthService {

    private final UserRepository repo;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    @Value("${jwt.secret}")
    private String secret;

    private static final long JWT_EXPIRATION=24*60*60*1000;

    public AuthService(UserRepository repo) {
        this.repo = repo;
    }

    // ---------- REGISTER ----------
    public void register(AuthRequest req) {
        if (repo.existsByUsername(req.getUsername())) {
            throw new RuntimeException("Username already exists");
        }

        if (repo.existsByEmail(req.getEmail())) {
            throw new RuntimeException("Email already exists");
        }
        User user = new User();
        user.setUsername(req.getUsername());
        user.setEmail(req.getEmail());
        user.setPassword(encoder.encode(req.getPassword()));
        user.setRole(Role.USER);   // ✅ DEFAULT ROLE
        repo.save(user);
    }

    // ---------- LOGIN ----------
    public AuthResponse login(AuthRequest req, HttpServletResponse res) {

        User user = repo.findByUsername(req.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!encoder.matches(req.getPassword(), user.getPassword())) {
            throw new RuntimeException("Wrong credentials");
        }

        // ✅ JWT CONTAINS ROLE (NOT isAdmin)
        String token = Jwts.builder()
                .setSubject(user.getId().toString())
                .claim("role","ROLE_"+ user.getRole().name())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis()+JWT_EXPIRATION))
                .signWith(Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8)))
                .compact();

        Cookie cookie = new Cookie("access_token", token);
        cookie.setHttpOnly(true);
        cookie.setPath("/");
        cookie.setMaxAge((int)(JWT_EXPIRATION/1000));
        res.addCookie(cookie);

        return new AuthResponse(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                "ROLE_"+user.getRole().name()
        );
    }
}
