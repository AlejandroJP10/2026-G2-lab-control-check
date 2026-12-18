package es.us.dp1.g2_26_27.control_check_2.booking.planner;

import org.jpatterns.gof.CommandPattern;

/**
 * ConcreteCommand: frees a booked slot.
 */
@CommandPattern.ConcreteCommand
public class CancelCommand implements PlannerCommand {

    private final Timetable timetable;
    private final Slot slot;
    private String teacher; // the teacher that had booked the slot, to undo the cancellation

    public CancelCommand(Timetable timetable, Slot slot) {
        this.timetable = timetable;
        this.slot = slot;
    }

    @Override
    public void execute() {
        if (!timetable.isBooked(slot))
            throw new IllegalStateException("The slot " + slot + " is not booked");
        teacher = timetable.release(slot);
    }

    @Override
    public void undo() {
        timetable.assign(slot, teacher);
    }

    @Override
    public String getDescription() {
        return "cancel " + slot;
    }
}
