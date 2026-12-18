package es.us.dp1.g2_26_27.control_check_2.booking.planner;

import org.jpatterns.gof.CommandPattern;

/**
 * ConcreteCommand: books a free slot for a teacher.
 */
@CommandPattern.ConcreteCommand
public class BookCommand implements PlannerCommand {

    private final Timetable timetable;
    private final Slot slot;
    private final String teacher;

    public BookCommand(Timetable timetable, Slot slot, String teacher) {
        this.timetable = timetable;
        this.slot = slot;
        this.teacher = teacher;
    }

    @Override
    public void execute() {
        if (timetable.isBooked(slot))
            throw new IllegalStateException("The slot " + slot + " is already booked");
        timetable.assign(slot, teacher);
    }

    @Override
    public void undo() {
        timetable.release(slot);
    }

    @Override
    public String getDescription() {
        return "book " + slot + " " + teacher;
    }
}
