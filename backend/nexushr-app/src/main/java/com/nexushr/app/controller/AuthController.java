package com.nexushr.app.controller;

import com.nexushr.common.web.ApiResponse;
import com.nexushr.domain.dto.AuthRequests;
import com.nexushr.domain.dto.AuthResponses;
import com.nexushr.domain.service.AuthApplicationService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AuthApplicationService authApplicationService;

    public AuthController(AuthApplicationService authApplicationService) {
        this.authApplicationService = authApplicationService;
    }

    @PostMapping("/signup")
    public ResponseEntity<ApiResponse<AuthResponses.TokenPair>> signUp(@Valid @RequestBody AuthRequests.SignUpRequest request) {
        return ResponseEntity.ok(ApiResponse.success(authApplicationService.signUp(request), "User registered successfully"));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthResponses.TokenPair>> login(@Valid @RequestBody AuthRequests.LoginRequest request) {
        return ResponseEntity.ok(ApiResponse.success(authApplicationService.login(request), "Login successful"));
    }

    @PostMapping("/refresh")
    public ResponseEntity<ApiResponse<AuthResponses.TokenPair>> refresh(@Valid @RequestBody AuthRequests.RefreshRequest request) {
        return ResponseEntity.ok(ApiResponse.success(authApplicationService.refresh(request), "Token refreshed"));
    }

    @PostMapping("/logout")
    public ResponseEntity<ApiResponse<Void>> logout(@Valid @RequestBody AuthRequests.RefreshRequest request) {
        authApplicationService.logout(request.refreshToken());
        return ResponseEntity.ok(ApiResponse.success(null, "Logged out"));
    }

    @GetMapping("/me")
    public ResponseEntity<ApiResponse<AuthResponses.AuthUser>> me() {
        return ResponseEntity.ok(ApiResponse.success(authApplicationService.currentUser(), "Current user"));
    }
}

