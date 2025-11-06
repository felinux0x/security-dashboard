package com.example.securitydashboard;

import com.example.securitydashboard.domain.Role;
import com.example.securitydashboard.domain.User;
import com.example.securitydashboard.repository.RoleRepository;
import com.example.securitydashboard.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;

@Component
public class DataLoader implements CommandLineRunner {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public DataLoader(UserRepository userRepository, RoleRepository roleRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        // Create Roles if they don't exist
        Role adminRole = roleRepository.findByName("ROLE_ADMIN");
        if (adminRole == null) {
            adminRole = new Role("ROLE_ADMIN");
            roleRepository.save(adminRole);
        }

        Role analystRole = roleRepository.findByName("ROLE_ANALYST");
        if (analystRole == null) {
            analystRole = new Role("ROLE_ANALYST");
            roleRepository.save(analystRole);
        }

        // Create Admin User if not exists
        if (userRepository.findByUsername("admin") == null) {
            User adminUser = new User();
            adminUser.setUsername("admin");
            adminUser.setPassword(passwordEncoder.encode("adminpass"));
            Set<Role> adminRoles = new HashSet<>();
            adminRoles.add(adminRole);
            adminUser.setRoles(adminRoles);
            userRepository.save(adminUser);
        }

        // Create Analyst User if not exists
        if (userRepository.findByUsername("analyst") == null) {
            User analystUser = new User();
            analystUser.setUsername("analyst");
            analystUser.setPassword(passwordEncoder.encode("analystpass"));
            Set<Role> analystRoles = new HashSet<>();
            analystRoles.add(analystRole);
            analystUser.setRoles(analystRoles);
            userRepository.save(analystUser);
        }
    }
}
