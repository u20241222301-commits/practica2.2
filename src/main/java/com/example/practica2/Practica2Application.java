package com.example.practica2;

import com.example.practica2.persistence.entity.Role;
import com.example.practica2.persistence.entity.UserEntity;
import com.example.practica2.persistence.repository.RoleRepository;
import com.example.practica2.persistence.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class Practica2Application {

    public static void main(String[] args) {
        SpringApplication.run(Practica2Application.class, args);
    }

    @Bean
    public CommandLineRunner initData(UserRepository userRepo, RoleRepository roleRepo, PasswordEncoder encoder) {
        return args -> {

            // Roles
            Role acomodador = roleRepo.findByName("ACOMODADOR").orElseGet(() -> roleRepo.save(new Role(null, "ACOMODADOR")));
            Role cliente = roleRepo.findByName("CLIENTE").orElseGet(() -> roleRepo.save(new Role(null, "CLIENTE")));

            // Admin
            if (userRepo.findByUsername("admin").isEmpty()) {
                UserEntity admin = new UserEntity();
                admin.setUsername("admin");
                admin.setPassword(encoder.encode("admin123"));
                admin.getRoles().add(acomodador);
                userRepo.save(admin);
            }

            // Cliente
            if (userRepo.findByUsername("cliente").isEmpty()) {
                UserEntity cli = new UserEntity();
                cli.setUsername("cliente");
                cli.setPassword(encoder.encode("cliente123"));
                cli.getRoles().add(cliente);
                userRepo.save(cli);
            }
        };
    }
}
