package com.example.securitydashboard.repository;

import com.example.securitydashboard.domain.Host;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HostRepository extends JpaRepository<Host, Long> {
}
