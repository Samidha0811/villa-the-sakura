package com.sakura.villa.config;

import com.sakura.villa.models.ERole;
import com.sakura.villa.models.Role;
import com.sakura.villa.repository.RoleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initRoles(RoleRepository roleRepository) {
        return args -> {
            if (roleRepository.count() == 0) {
                roleRepository.save(new Role(null, ERole.ROLE_USER));
                roleRepository.save(new Role(null, ERole.ROLE_MANAGER));
                roleRepository.save(new Role(null, ERole.ROLE_SUPER_ADMIN));
                System.out.println("Roles initialized: ROLE_USER, ROLE_MANAGER, ROLE_SUPER_ADMIN");
            }
        };
    }
}
