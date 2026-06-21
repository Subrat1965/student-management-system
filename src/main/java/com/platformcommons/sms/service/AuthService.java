package com.platformcommons.sms.service;

import com.platformcommons.sms.dto.AdminLoginRequest;
import com.platformcommons.sms.dto.StudentResponse;
import com.platformcommons.sms.dto.StudentValidationRequest;
import com.platformcommons.sms.exception.BadRequestException;
import com.platformcommons.sms.mapper.StudentMapper;
import com.platformcommons.sms.repository.StudentRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;

    public AuthService(
            AuthenticationManager authenticationManager,
            StudentRepository studentRepository,
            StudentMapper studentMapper
    ) {
        this.authenticationManager = authenticationManager;
        this.studentRepository = studentRepository;
        this.studentMapper = studentMapper;
    }

    public String adminLogin(AdminLoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );
        return "Admin login successful";
    }

    public StudentResponse validateStudent(StudentValidationRequest request) {
        return studentRepository
                .findByStudentCodeAndDateOfBirth(request.getStudentCode(), request.getDateOfBirth())
                .map(studentMapper::toResponse)
                .orElseThrow(() -> new BadRequestException("Invalid student_code or date_of_birth"));
    }
}
