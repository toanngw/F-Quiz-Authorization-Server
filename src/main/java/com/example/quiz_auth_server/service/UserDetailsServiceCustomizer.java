package com.example.quiz_auth_server.service;

import com.example.quiz_auth_server.repository.HostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class UserDetailsServiceCustomizer implements UserDetailsService {

    private final HostRepository hostRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        return hostRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Host doesn't existed"));

    }
}
