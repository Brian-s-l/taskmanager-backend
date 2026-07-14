package com.example.taskmanager.service.impl;

import com.example.taskmanager.entity.Tarea;
import com.example.taskmanager.repository.TareaRepository;
import com.example.taskmanager.service.TareaService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TareaServiceImpl implements TareaService {

    private final TareaRepository tareaRepository;

    public TareaServiceImpl(TareaRepository tareaRepository) {
        this.tareaRepository = tareaRepository;
    }

    @Override
    public Tarea guardar(Tarea tarea) {
        return tareaRepository.save(tarea);
    }

    @Override
    public void eliminar(Long id) {
        tareaRepository.deleteById(id);
    }

    @Override
    public List<Tarea> listar() {
        return tareaRepository.findAll();
    }

    @Override
    public List<Tarea> listarPorUsuario(String username) {
        return tareaRepository.findByUsuarioUsername(username);
    }
}