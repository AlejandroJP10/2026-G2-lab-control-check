package es.us.dp1.g2_26_27.control_check_2.booking;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Agenda de un aula que devuelve GET /api/v1/classrooms/{id}/agenda.
 * No referencia ninguna entidad: solo textos, números y fechas.
 */
public record ClassroomAgenda(String classroom, Integer capacity, List<AgendaBooking> bookings, Double bookedHours) {

    /** Una reserva no cancelada del aula. */
    public record AgendaBooking(LocalDateTime start, LocalDateTime end, String teacher, String course) {
    }
}
