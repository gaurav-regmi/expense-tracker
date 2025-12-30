package com.expense.tracker.user.controller;

import com.expense.tracker.builder.ResponseBuilder;
import com.expense.tracker.dto.ServerResponse;
import com.expense.tracker.user.dto.LoginRequest;
import com.expense.tracker.user.dto.RegisterRequest;
import com.expense.tracker.user.service.AuthService;
import lombok.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("register")
    public ResponseEntity<?> register(@RequestBody @NonNull RegisterRequest req) {
        ServerResponse response = authService.register(req);
        return ResponseBuilder.response(response);
    }

    @PostMapping("login")
    public ResponseEntity<?> login(@RequestBody @NonNull LoginRequest req) {
        ServerResponse response = authService.login(req);
        return ResponseBuilder.response(response);
    }
}
