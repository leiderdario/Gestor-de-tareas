package com.uc.cartagena.tareas.servicio;

import com.uc.cartagena.tareas.dominio.*;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.*;
import static org.assertj.core.api.Assertions.*;

class TareaServiceTest {
    @Test
    void flujoCRUD() {
        TareaService service = new TareaService();
        Tarea t = service.crear("titulo", Prioridad.ALTA, null);
        assertThat(service.listar(Optional.empty())).contains(t);
        service.completar(t.getId());
        assertThat(service.buscarPorId(t.getId()).get().isCompletada()).isTrue();
        service.eliminar(t.getId());
        assertThat(service.listar(Optional.empty())).doesNotContain(t);
    }

    @Test
    void filtroPorPrioridad() {
        TareaService service = new TareaService();
        service.crear("t1", Prioridad.BAJA, null);
        Tarea t2 = service.crear("t2", Prioridad.ALTA, null);
        List<Tarea> altas = service.listar(Optional.of(Prioridad.ALTA));
        assertThat(altas).contains(t2);
        assertThat(altas).allMatch(t -> t.getPrioridad() == Prioridad.ALTA);
    }

    @Test
    void unicidadDeIdsEnConcurrencia() throws Exception {
        TareaService service = new TareaService();
        Set<String> ids = ConcurrentHashMap.newKeySet();
        Runnable crearTarea = () -> ids.add(service.crear("t", Prioridad.MEDIA, null).getId());
        Thread t1 = new Thread(crearTarea);
        Thread t2 = new Thread(crearTarea);
        t1.start(); t2.start();
        t1.join(); t2.join();
        assertThat(ids).hasSize(2);
    }
}
