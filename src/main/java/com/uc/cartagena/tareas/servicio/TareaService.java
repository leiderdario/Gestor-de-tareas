package com.uc.cartagena.tareas.servicio;

import com.uc.cartagena.tareas.dominio.*;
import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class TareaService {
    private final ConcurrentHashMap<String, Tarea> repo = new ConcurrentHashMap<>();

    public Tarea crear(String titulo, Prioridad prioridad, LocalDate fechaLimite) {
        String id = UUID.randomUUID().toString();
        Tarea tarea = new Tarea(id, titulo, prioridad, fechaLimite);
        repo.put(id, tarea);
        return tarea;
    }

    public List<Tarea> listar(Optional<Prioridad> filtroPrioridad) {
        return repo.values().stream()
            .filter(t -> filtroPrioridad.map(p -> t.getPrioridad() == p).orElse(true))
            .collect(Collectors.toList());
    }

    public void completar(String id) {
        Tarea tarea = repo.get(id);
        if (tarea == null) throw new NoSuchElementException("Tarea no encontrada");
        tarea.completar();
    }

    public void eliminar(String id) {
        if (repo.remove(id) == null) throw new NoSuchElementException("Tarea no encontrada");
    }

    public Optional<Tarea> buscarPorId(String id) {
        return Optional.ofNullable(repo.get(id));
    }
}
