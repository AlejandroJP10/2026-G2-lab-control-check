package es.us.dp1.g2_26_27.control_check_2.booking.planner;

import java.util.List;

/**
 * Plans the weekly bookings of the classrooms of the school. The public methods
 * of this class must keep their signatures; its implementation, and any other
 * class you need, are up to you (see the statement of Test 2).
 */
public class WeeklyPlanner {

    private final Timetable timetable = new Timetable();

    // ------------------------------------------------------------------
    // Operations of the planner
    // ------------------------------------------------------------------

    public void book(Slot slot, String teacher) {
        // TODO: Implement to solve Test 2
    }

    public void cancel(Slot slot) {
        // TODO: Implement to solve Test 2
    }

    public void move(Slot from, Slot to) {
        // TODO: Implement to solve Test 2
    }

    public void undo() {
        // TODO: Implement to solve Test 2
    }

    public void redo() {
        // TODO: Implement to solve Test 2
    }

    public List<String> getHistory() {
        // TODO: Implement to solve Test 2
        return null;
    }

    // ------------------------------------------------------------------
    // Already implemented: queries on the timetable
    // ------------------------------------------------------------------

    /** The username of the teacher that has booked the slot, or null if it is free. */
    public String whoBooked(Slot slot) {
        return timetable.teacherAt(slot);
    }

    /** Number of booked slots. */
    public int bookedSlots() {
        return timetable.size();
    }
}
