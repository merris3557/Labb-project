package com.example.demo.User;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.jwt.JwtUtils;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtils jwtUtils;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequestDto request) {
        // 1. 根據 Email 找人
        return userRepo.findByEmail(request.getEmail())
                .map(user -> {
                    if (passwordEncoder.matches(request.getPassword(), user.getPassword())) {
                        // 3. 成功則產生 Token
                        String token = jwtUtils.generateToken(user.getEmail());
                        Map<String, String> map = new HashMap<>();
                        map.put("token", token);
                        map.put("name", user.getName());
                        return ResponseEntity.ok(map);
                    }
                    return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("密碼錯誤");
                })
                .orElse(ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("帳號不存在"));
    }
}