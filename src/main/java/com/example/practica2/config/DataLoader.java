package com.example.practica2.config;

import com.example.practica2.persistence.entity.Role;
import com.example.practica2.persistence.entity.UserEntity;
import com.example.practica2.persistence.repository.RoleRepository;
import com.example.practica2.persistence.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataLoader {

    @Bean
    public CommandLineRunner loadInitialData(UserRepository userRepo,
                                             RoleRepository roleRepo,
                                             PasswordEncoder passwordEncoder) {
        return args -> {

            // Crear roles si no existen
            Role acomodador = roleRepo.findByName("ACOMODADOR")
                    .orElseGet(() -> roleRepo.save(new Role(null, "ACOMODADOR")));

            Role cliente = roleRepo.findByName("CLIENTE")
                    .orElseGet(() -> roleRepo.save(new Role(null, "CLIENTE")));

            // Crear usuario Admin si no existe
            if (userRepo.findByUsername("admin").isEmpty()) {
                UserEntity admin = new UserEntity();
                admin.setUsername("admin");
                admin.setPassword(passwordEncoder.encode("admin123"));
                admin.getRoles().add(acomodador);
                userRepo.save(admin);
            }

            // Crear usuario Cliente si no existe
            if (userRepo.findByUsername("cliente").isEmpty()) {
                UserEntity clienteUser = new UserEntity();
                clienteUser.setUsername("cliente");
                clienteUser.setPassword(passwordEncoder.encode("cliente123"));
                clienteUser.getRoles().add(cliente);
                userRepo.save(clienteUser);
            }

            System.out.println("Usuarios y roles inicializados correctamente.");
        };
    }
}
