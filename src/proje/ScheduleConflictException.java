package proje;
// Custom Exception: thrown when schedule conflict occurs
public class ScheduleConflictException extends Exception {
    public ScheduleConflictException(String message) {
        super(message);
    }
}