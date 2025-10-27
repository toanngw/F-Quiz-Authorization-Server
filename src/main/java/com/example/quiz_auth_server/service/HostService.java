package com.example.quiz_auth_server.service;

import com.example.quiz_auth_server.dto.request.HostCreateRequest;
import com.example.quiz_auth_server.dto.response.HostCreateResponse;
import com.example.quiz_auth_server.entity.Host;
import com.example.quiz_auth_server.repository.HostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class HostService {
    private final HostRepository hostRepository;

    public HostCreateResponse create(HostCreateRequest request) {
        if (hostRepository.existsByEmail(request.getEmail()))
            throw new RuntimeException("Email already existed");

        PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

        Host host = Host.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .status(request.getStatus())
                .build();

        Host saveHost = hostRepository.save(host);

        return HostCreateResponse.builder()
                .email(saveHost.getEmail())
                .build();
    }
}
