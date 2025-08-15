package com.sreejon.tourmanagement.security;

import com.sreejon.tourmanagement.entity.Role;
import com.sreejon.tourmanagement.entity.User;
import com.sreejon.tourmanagement.repository.RoleRepository;
import com.sreejon.tourmanagement.repository.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepo;
    private final UserRepository userRepo;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.roles:ROLE_ADMIN,ROLE_USER}")
    private String[] defaultRoles;

    @Value("${app.default-admin.username:admin}")
    private String defaultAdminUsername;

    @Value("${app.default-admin.password:admin123}")
    private String defaultAdminPassword;

    @Value("${app.default-admin.email:admin@site.com}")
    private String defaultAdminEmail;

    public DataInitializer(RoleRepository roleRepo, UserRepository userRepo, PasswordEncoder passwordEncoder) {
        this.roleRepo = roleRepo;
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        // 1️⃣ Ensure all roles exist
        Set<Role> roleSet = new HashSet<>();
        for (String roleName : defaultRoles) {
            Role role = roleRepo.findByName(roleName)
                    .orElseGet(() -> {
                        Role newRole = new Role(null, roleName);
                        roleRepo.save(newRole);
                        System.out.println("✅ Created role: " + roleName);
                        return newRole;
                    });
            roleSet.add(role);
        }

        //  Create default admin if missing
        if (userRepo.findByUsername(defaultAdminUsername).isEmpty()) {
            User admin = new User();
            admin.setUsername(defaultAdminUsername);
            admin.setEmail(defaultAdminEmail);
            admin.setPassword(passwordEncoder.encode(defaultAdminPassword));
            admin.setRoles(roleSet); // Give all available roles
            userRepo.save(admin);

            System.out.printf("✅ Default admin created: %s / %s%n", defaultAdminUsername, defaultAdminPassword);
        } else {
            System.out.println("ℹ️ Default admin already exists, skipping creation.");
        }
    }
}
