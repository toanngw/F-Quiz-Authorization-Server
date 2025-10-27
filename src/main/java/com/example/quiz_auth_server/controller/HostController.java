package com.example.quiz_auth_server.controller;

import com.example.quiz_auth_server.dto.request.HostCreateRequest;
import com.example.quiz_auth_server.dto.response.HostCreateResponse;
import com.example.quiz_auth_server.service.HostService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.http.HttpResponse;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/hosts")
public class HostController {
    private final HostService hostService;

    @PostMapping
    public ResponseEntity<HostCreateResponse> create(@Valid @RequestBody HostCreateRequest request) {
        HostCreateResponse response = this.hostService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
