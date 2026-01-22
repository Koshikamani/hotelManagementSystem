package com.hb.hotelbooking.controller;

import com.hb.hotelbooking.dto.AuthRequest;
import com.hb.hotelbooking.dto.AuthResponse;
import com.hb.hotelbooking.service.AuthService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService service;

    public AuthController(AuthService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public String register(@RequestBody AuthRequest req) {
        service.register(req);
        return "User has been created.";
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthRequest req, HttpServletResponse res) {
        return service.login(req, res);
    }
}
