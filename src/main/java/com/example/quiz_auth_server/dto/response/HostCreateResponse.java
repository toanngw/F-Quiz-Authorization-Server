package com.example.quiz_auth_server.dto.response;


import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Builder
public class HostCreateResponse {
    private String email;
}
