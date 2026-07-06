package com.marchub.backend.controller;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.marchub.backend.dto.ApiResponse;
import com.marchub.backend.dto.AuthRequest;
import com.marchub.backend.model.User;
import com.marchub.backend.repository.UserRepository;

import jakarta.validation.Valid;

// ════════════════════════════════════════════════════════════
// AuthController — equivalent to app.post('/register') and
// app.post('/login') in the Node.js server.js
// ════════════════════════════════════════════════════════════

@RestController
@RequestMapping("/")   // routes become /register and /login, same as before
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    // BCryptPasswordEncoder replaces bcryptjs.hash() / bcryptjs.compare()
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);

    // ── POST /register ──────────────────────────────────────
    @PostMapping("/register")
    public ResponseEntity<ApiResponse> register(@Valid @RequestBody AuthRequest req) {

        if (req.getName() == null || req.getName().isBlank()) {
            return ResponseEntity.badRequest().body(ApiResponse.fail("All fields are required."));
        }

        // Duplicate email check — same as User.findOne({email}) in Mongoose
        if (userRepository.existsByEmail(req.getEmail().toLowerCase())) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(ApiResponse.fail("Email is already registered."));
        }

        // Hash password — replaces await bcrypt.hash(password, 12)
        String hashed = encoder.encode(req.getPassword());

        User user = new User();
        user.setName(req.getName());
        user.setEmail(req.getEmail().toLowerCase());
        user.setPassword(hashed);

        User saved = userRepository.save(user);

        Map<String, String> userOut = new HashMap<>();
        userOut.put("name", saved.getName());
        userOut.put("email", saved.getEmail());

        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok(userOut));
    }

    // ── POST /login ─────────────────────────────────────────
    @PostMapping("/login")
    public ResponseEntity<ApiResponse> login(@Valid @RequestBody AuthRequest req) {

        Optional<User> found = userRepository.findByEmail(req.getEmail().toLowerCase());

        if (found.isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(ApiResponse.fail("Invalid email or password."));
        }

        User user = found.get();

        // Compare hashed password — replaces await bcrypt.compare(password, user.password)
        if (!encoder.matches(req.getPassword(), user.getPassword())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(ApiResponse.fail("Invalid email or password."));
        }

        Map<String, String> userOut = new HashMap<>();
        userOut.put("name", user.getName());
        userOut.put("email", user.getEmail());

        return ResponseEntity.ok(ApiResponse.ok(userOut));
    }
}