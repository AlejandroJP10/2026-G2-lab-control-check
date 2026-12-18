package es.us.dp1.g2_26_27.control_check_2.booking;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/classrooms")
public class ClassroomController {

    ClassroomService classroomService;

    @Autowired
    public ClassroomController(ClassroomService classroomService) {
        this.classroomService = classroomService;
    }

    @GetMapping("/{classroomId}")
    public ResponseEntity<Classroom> findById(@PathVariable Integer classroomId) {
        return ResponseEntity.ok(classroomService.findById(classroomId));
    }

    @GetMapping("/{classroomId}/agenda")
    public ResponseEntity<ClassroomAgenda> getAgenda(@PathVariable Integer classroomId) {
        // findById lanza ResourceNotFoundException si no existe el aula -> 404
        Classroom classroom = classroomService.findById(classroomId);

        // Reservas no canceladas, ordenadas por su instante de inicio
        List<RoomBooking> active = new ArrayList<>();
        for (RoomBooking b : classroomService.findBookings(classroom)) {
            if (!Boolean.TRUE.equals(b.getCancelled()))
                active.add(b);
        }
        active.sort(Comparator.comparing(RoomBooking::getStartTime));

        List<ClassroomAgenda.AgendaBooking> bookings = new ArrayList<>();
        double bookedHours = 0.0;
        for (RoomBooking b : active) {
            String course = b.getCourse() != null ? b.getCourse().getTitle() : null;
            bookings.add(new ClassroomAgenda.AgendaBooking(b.getStartTime(), b.getEndTime(),
                    b.getBookedBy().getUsername(), course));
            bookedHours += Duration.between(b.getStartTime(), b.getEndTime()).toMinutes() / 60.0;
        }

        return ResponseEntity.ok(new ClassroomAgenda(classroom.getName(), classroom.getCapacity(), bookings, bookedHours));
    }
}
