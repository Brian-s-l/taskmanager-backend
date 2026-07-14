package com.example.taskmanager.config;

import com.example.taskmanager.entity.Rol;
import com.example.taskmanager.entity.Usuario;
import com.example.taskmanager.repository.RolRepository;
import com.example.taskmanager.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Set;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner init(UsuarioRepository usuarioRepo,
            RolRepository rolRepo,
            PasswordEncoder encoder) {
        return args -> {

            // 🔹 Buscar o crear rol ADMIN
            Rol adminRol = rolRepo.findByNombre("ADMIN").orElse(null);
            if (adminRol == null) {
                adminRol = new Rol();
                adminRol.setNombre("ADMIN");
                rolRepo.save(adminRol);
            }

            // 🔹 Buscar o crear rol USER
            Rol userRol = rolRepo.findByNombre("USER").orElse(null);
            if (userRol == null) {
                userRol = new Rol();
                userRol.setNombre("USER");
                rolRepo.save(userRol);
            }

            // 🔹 Buscar o crear usuario admin
            if (!usuarioRepo.existsByUsername("admin")) {
                Usuario admin = new Usuario();
                admin.setUsername("admin");
                admin.setPassword(encoder.encode("1234"));
                admin.setEnabled(true);
                admin.setRoles(Set.of(adminRol));

                usuarioRepo.save(admin);
            }
        };
    }
}