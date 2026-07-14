package com.example.taskmanager.controller;

import org.springframework.web.bind.annotation.*;
import com.example.taskmanager.entity.Tarea;
import com.example.taskmanager.service.TareaService;
import org.springframework.security.core.Authentication;
import com.example.taskmanager.entity.Usuario;
import com.example.taskmanager.repository.UsuarioRepository;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/user/tareas")
public class TareaController {

    private final TareaService tareaService;
    private final UsuarioRepository usuarioRepository;

    public TareaController(TareaService tareaService, UsuarioRepository usuarioRepository) {
        this.tareaService = tareaService;
        this.usuarioRepository = usuarioRepository;
    }

    @PostMapping
    public Tarea guardar(@RequestBody Tarea tarea, Authentication auth) {

        String username = auth.getName();

        Usuario usuario = usuarioRepository.findByUsername(username)
                .orElseThrow();

        tarea.setUsuario(usuario); // 🔥 AQUÍ SE ASIGNA

        return tareaService.guardar(tarea);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        tareaService.eliminar(id);
    }

    @PutMapping("/{id}")
    public Tarea actualizar(@PathVariable Long id, @RequestBody Tarea tarea) {
        tarea.setId(id);
        return tareaService.guardar(tarea);
    }

    @GetMapping
    public java.util.List<Tarea> listar(Authentication auth) {

        String username = auth.getName();

        return tareaService.listarPorUsuario(username);
    }

}