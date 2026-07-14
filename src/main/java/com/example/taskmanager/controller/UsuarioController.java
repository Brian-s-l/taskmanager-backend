package com.example.taskmanager.controller;

import com.example.taskmanager.dto.UsuarioDTO;
import com.example.taskmanager.entity.Usuario;
import com.example.taskmanager.entity.Rol;
import com.example.taskmanager.repository.UsuarioRepository;
import com.example.taskmanager.repository.RolRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/admin/usuarios")
public class UsuarioController {

    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioController(UsuarioRepository usuarioRepository,
            RolRepository rolRepository,
            PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.rolRepository = rolRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // 🔹 LISTAR USUARIOS
    @GetMapping
    public List<Usuario> listar() {
        return usuarioRepository.findAll();
    }

    // 🔹 CREAR USUARIO (CORREGIDO CON DTO)
    @PostMapping
    public Usuario crear(@RequestBody UsuarioDTO dto) {

        // 🔥 VALIDAR SI YA EXISTE
        if (usuarioRepository.findByUsername(dto.getUsername()).isPresent()) {
            throw new RuntimeException("El usuario ya existe");
        }

        Usuario usuario = new Usuario();
        usuario.setUsername(dto.getUsername());
        usuario.setPassword(passwordEncoder.encode(dto.getPassword()));

        // 🔥 ASEGURAR QUE EXISTA EL ROL USER
        Rol rolUser = rolRepository.findByNombre("USER")
                .orElseGet(() -> {
                    Rol nuevo = new Rol();
                    nuevo.setNombre("USER");
                    return rolRepository.save(nuevo);
                });

        usuario.setRoles(Set.of(rolUser));
        usuario.setEnabled(true);

        return usuarioRepository.save(usuario);
    }

    // 🔹 ELIMINAR
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        usuarioRepository.deleteById(id);
    }

    // 🔹 ACTUALIZAR
    @PutMapping("/{id}")
    public Usuario actualizar(@PathVariable Long id, @RequestBody UsuarioDTO dto) {

        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        usuario.setUsername(dto.getUsername());
        usuario.setPassword(passwordEncoder.encode(dto.getPassword()));

        return usuarioRepository.save(usuario);
    }
}