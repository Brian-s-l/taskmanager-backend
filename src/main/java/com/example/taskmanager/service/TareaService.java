package com.example.taskmanager.service;

import com.example.taskmanager.entity.Tarea;
import java.util.List;

public interface TareaService {
    List<Tarea> listar();

    Tarea guardar(Tarea tarea);

    void eliminar(Long id);

    List<Tarea> listarPorUsuario(String username);
}