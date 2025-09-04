package com.uc.cartagena.tareas.dominio;

import java.time.LocalDate;
import java.util.Objects;

public class Tarea {
    private final String id;
    private final String titulo;
    private final Prioridad prioridad;
    private final LocalDate fechaLimite;
    private boolean completada;

    public Tarea(String id, String titulo, Prioridad prioridad, LocalDate fechaLimite) {
        if (titulo == null || titulo.trim().isEmpty() || titulo.length() > 100) {
            throw new IllegalArgumentException("El título debe tener entre 1 y 100 caracteres.");
        }
        if (prioridad == null) {
            throw new IllegalArgumentException("La prioridad es obligatoria.");
        }
        if (fechaLimite != null && fechaLimite.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha límite debe ser hoy o futura.");
        }
        this.id = Objects.requireNonNull(id);
        this.titulo = titulo;
        this.prioridad = prioridad;
        this.fechaLimite = fechaLimite;
        this.completada = false;
    }

    public String getId() { return id; }
    public String getTitulo() { return titulo; }
    public Prioridad getPrioridad() { return prioridad; }
    public LocalDate getFechaLimite() { return fechaLimite; }
    public boolean isCompletada() { return completada; }

    public void completar() { this.completada = true; }
}
