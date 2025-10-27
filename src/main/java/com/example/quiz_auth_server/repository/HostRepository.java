package com.example.quiz_auth_server.repository;

import com.example.quiz_auth_server.entity.Host;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface HostRepository extends JpaRepository<Host, Long> {

    Optional<Host> findByHostUuid(UUID hostUuid);

    Optional<Host> findByEmail(String email);

    boolean existsByEmail(String email);
}
