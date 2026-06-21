package com.platformcommons.sms.controller;

import com.platformcommons.sms.dto.AdminLoginRequest;
import com.platformcommons.sms.dto.StudentResponse;
import com.platformcommons.sms.dto.StudentValidationRequest;
import com.platformcommons.sms.service.AuthService;
import jakarta.validation.Valid;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/admin/login")
    public ResponseEntity<Map<String, String>> adminLogin(@Valid @RequestBody AdminLoginRequest request) {
        return ResponseEntity.ok(Map.of("message", authService.adminLogin(request)));
    }

    @PostMapping("/student/validate")
    public ResponseEntity<StudentResponse> validateStudent(@Valid @RequestBody StudentValidationRequest request) {
        return ResponseEntity.ok(authService.validateStudent(request));
    }
}
