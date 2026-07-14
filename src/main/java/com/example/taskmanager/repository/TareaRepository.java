package com.example.taskmanager.repository;

import com.example.taskmanager.entity.Tarea;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TareaRepository extends JpaRepository<Tarea, Long> {
    java.util.List<Tarea> findByUsuarioUsername(String username);
}
