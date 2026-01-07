package com.hotel.hotelbooking.security;

import com.hotel.hotelbooking.dto.AuthRequestDTO;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final JwtUtil jwtUtil;

    public AuthController(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody AuthRequestDTO request) {

        // TEMP logic (can be DB-based later)
        if ("admin".equals(request.getUsername())
                && "admin123".equals(request.getPassword())) {

            String token = jwtUtil.generateToken(request.getUsername());
            return Map.of("token", token);
        }

        throw new RuntimeException("Invalid username or password");
    }
}
