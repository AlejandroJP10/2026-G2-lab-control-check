package es.us.dp1.g2_26_27.control_check_2.booking;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

public interface ClassroomRepository extends CrudRepository<Classroom, Integer> {

    @Query("SELECT c FROM Classroom c "
            + "WHERE c.capacity >= ?1 "
            + "AND NOT EXISTS (SELECT b FROM RoomBooking b "
            + "                WHERE b.classroom = c AND b.cancelled = false "
            + "                AND b.startTime < ?3 AND b.endTime > ?2) "
            + "ORDER BY c.capacity ASC, c.name ASC")
    List<Classroom> findAvailableClassrooms(Integer minCapacity, LocalDateTime from, LocalDateTime to);
    // TODO: Implement to solve Test 1
}
