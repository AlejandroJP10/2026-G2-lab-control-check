package es.us.dp1.g2_26_27.control_check_2.booking.planner;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

import org.jpatterns.gof.CommandPattern;

/**
 * Plans the weekly bookings of the classrooms of the school. The public methods
 * of this class must keep their signatures; its implementation, and any other
 * class you need, are up to you (see the statement of Test 2).
 */
@CommandPattern.Invoker
public class WeeklyPlanner {

    private final Timetable timetable = new Timetable();

    /** Operations performed and not undone, from the oldest to the most recent. */
    private final List<PlannerCommand> done = new ArrayList<>();

    /** Operations undone that can be redone (the last one undone on top). */
    private final Deque<PlannerCommand> undone = new ArrayDeque<>();

    // ------------------------------------------------------------------
    // Operations of the planner
    // ------------------------------------------------------------------

    public void book(Slot slot, String teacher) {
        execute(new BookCommand(timetable, slot, teacher));
    }

    public void cancel(Slot slot) {
        execute(new CancelCommand(timetable, slot));
    }

    public void move(Slot from, Slot to) {
        execute(new MoveCommand(timetable, from, to));
    }

    public void undo() {
        if (done.isEmpty())
            throw new IllegalStateException("There is no operation to undo");
        PlannerCommand command = done.remove(done.size() - 1);
        command.undo();
        undone.push(command);
    }

    public void redo() {
        if (undone.isEmpty())
            throw new IllegalStateException("There is no operation to redo");
        PlannerCommand command = undone.pop();
        command.execute();
        done.add(command);
    }

    public List<String> getHistory() {
        List<String> history = new ArrayList<>();
        for (PlannerCommand command : done)
            history.add(command.getDescription());
        return history;
    }

    /**
     * Executes a new operation. If it is rejected (it throws an exception), nothing is
     * recorded; if not, it goes to the history and the operations undone can no longer be redone.
     */
    private void execute(PlannerCommand command) {
        command.execute();
        done.add(command);
        undone.clear();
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
