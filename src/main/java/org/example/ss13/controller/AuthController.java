package org.example.ss13.controller;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.example.ss13.dto.LoginRequest;
import org.example.ss13.dto.RegisterRequest;
import org.example.ss13.model.User;
import org.example.ss13.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<?> login(
            @RequestBody LoginRequest request,
            HttpSession session){

        try {

            User user = authService.login(request);

            session.setAttribute("user", user);

            return ResponseEntity.ok(user);

        } catch (Exception e) {

            return ResponseEntity
                    .status(401)
                    .body("username or password incorrect");
        }
    }

    @PostMapping("/register")
    public User register(@RequestBody RegisterRequest request){
        return authService.register(request);
    }

    @GetMapping("/test")
    public String test(){
        return "API Public";
    }
}