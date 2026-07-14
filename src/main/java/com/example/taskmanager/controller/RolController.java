package com.example.taskmanager.controller;

import com.example.taskmanager.entity.Rol;
import com.example.taskmanager.repository.RolRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/admin/roles")
public class RolController {

    private final RolRepository rolRepository;

    public RolController(RolRepository rolRepository) {
        this.rolRepository = rolRepository;
    }

    // 🔹 LISTAR ROLES
    @GetMapping
    public List<Rol> listar() {
        return rolRepository.findAll();
    }

    // 🔹 CREAR ROL
    @PostMapping
    public Rol crear(@RequestBody Rol rol) {
        return rolRepository.save(rol);
    }

    // 🔹 ELIMINAR
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        rolRepository.deleteById(id);
    }
}