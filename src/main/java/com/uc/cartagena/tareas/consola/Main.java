package com.uc.cartagena.tareas.consola;

import com.uc.cartagena.tareas.dominio.*;
import com.uc.cartagena.tareas.servicio.*;
import java.time.LocalDate;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TareaService service = new TareaService();
        while (true) {
            System.out.println("\nGestor de Tareas");
            System.out.println("1. Crear tarea");
            System.out.println("2. Listar tareas");
            System.out.println("3. Completar tarea");
            System.out.println("4. Eliminar tarea");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            int op = Integer.parseInt(sc.nextLine());
            try {
                switch (op) {
                    case 1 -> {
                        System.out.print("Título: ");
                        String titulo = sc.nextLine();
                        System.out.print("Prioridad (BAJA, MEDIA, ALTA): ");
                        Prioridad prioridad = Prioridad.valueOf(sc.nextLine().toUpperCase());
                        System.out.print("Fecha límite (yyyy-MM-dd, opcional): ");
                        String fechaStr = sc.nextLine();
                        LocalDate fecha = fechaStr.isBlank() ? null : LocalDate.parse(fechaStr);
                        Tarea t = service.crear(titulo, prioridad, fecha);
                        System.out.println("Creada: " + t.getId());
                    }
                    case 2 -> {
                        System.out.print("Filtrar por prioridad (BAJA, MEDIA, ALTA, vacío para todas): ");
                        String p = sc.nextLine();
                        Optional<Prioridad> filtro = p.isBlank() ? Optional.empty() : Optional.of(Prioridad.valueOf(p.toUpperCase()));
                        service.listar(filtro).forEach(t -> System.out.println(t.getId() + " | " + t.getTitulo() + " | " + t.getPrioridad() + " | " + t.isCompletada()));
                    }
                    case 3 -> {
                        System.out.print("ID de tarea a completar: ");
                        String id = sc.nextLine();
                        service.completar(id);
                        System.out.println("Tarea completada.");
                    }
                    case 4 -> {
                        System.out.print("ID de tarea a eliminar: ");
                        String id = sc.nextLine();
                        service.eliminar(id);
                        System.out.println("Tarea eliminada.");
                    }
                    case 0 -> System.exit(0);
                    default -> System.out.println("Opción inválida.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
