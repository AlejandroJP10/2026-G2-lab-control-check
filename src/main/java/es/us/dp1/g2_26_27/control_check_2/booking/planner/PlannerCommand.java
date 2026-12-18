package es.us.dp1.g2_26_27.control_check_2.booking.planner;

import org.jpatterns.gof.CommandPattern;

/**
 * Command: an operation of the planner that can be executed and undone.
 */
@CommandPattern.Command
public interface PlannerCommand {

    /** Performs the operation. Throws IllegalStateException (changing nothing) if its precondition does not hold. */
    void execute();

    /** Leaves the timetable as it was before execute. */
    void undo();

    /** Description of the operation for the history. */
    String getDescription();
}
