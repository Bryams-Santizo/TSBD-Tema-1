package com.bryamssystems.tareas.Controller;

import com.bryamssystems.tareas.Entity.TareasEntity;

import com.bryamssystems.tareas.Repository.TareasRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tareas")
public class TareasController {
    @Autowired
    private TareasRepository tareaRepository;

    @GetMapping
    public List<TareasEntity> getAllTareas() {
        return tareaRepository.findAll();
    }

    @PostMapping
    public TareasEntity createTarea(@RequestBody TareasEntity tarea) {
        return tareaRepository.save(tarea);
    }





}
