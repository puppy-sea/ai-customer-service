package com.aics.backend.controller;

import com.aics.backend.common.Result;
import com.aics.backend.dto.AuthLoginRequest;
import com.aics.backend.dto.AuthLoginResponse;
import com.aics.backend.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    @PostMapping("/login")
    public Result<AuthLoginResponse> login(@Valid @RequestBody AuthLoginRequest request) {
        return Result.success(userService.login(request.getUsername(), request.getPassword()));
    }
}
