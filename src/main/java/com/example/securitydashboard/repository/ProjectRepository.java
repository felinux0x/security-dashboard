package com.example.securitydashboard.repository;

import com.example.securitydashboard.domain.Project;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository extends JpaRepository<Project, Long> {
}
