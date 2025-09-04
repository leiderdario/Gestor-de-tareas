package com.uc.cartagena.tareas.dominio;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.assertj.core.api.Assertions.*;

class TareaTest {
    @Test
    void tituloNoPuedeSerVacioONulo() {
        assertThatThrownBy(() -> new Tarea("id", "", Prioridad.ALTA, null)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new Tarea("id", null, Prioridad.ALTA, null)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void tituloLongitudLimite() {
        assertThatThrownBy(() -> new Tarea("id", "a", null, null)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new Tarea("id", "a".repeat(101), Prioridad.ALTA, null)).isInstanceOf(IllegalArgumentException.class);
        assertThat(new Tarea("id", "a", Prioridad.ALTA, null)).isNotNull();
        assertThat(new Tarea("id", "a".repeat(100), Prioridad.ALTA, null)).isNotNull();
    }

    @Test
    void fechaLimitePasadaRechazada() {
        LocalDate ayer = LocalDate.now().minusDays(1);
        assertThatThrownBy(() -> new Tarea("id", "titulo", Prioridad.ALTA, ayer)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void creacionValida() {
        LocalDate hoy = LocalDate.now();
        Tarea t = new Tarea("id", "titulo", Prioridad.MEDIA, hoy);
        assertThat(t.getId()).isEqualTo("id");
        assertThat(t.getTitulo()).isEqualTo("titulo");
        assertThat(t.getPrioridad()).isEqualTo(Prioridad.MEDIA);
        assertThat(t.getFechaLimite()).isEqualTo(hoy);
        assertThat(t.isCompletada()).isFalse();
    }
}
