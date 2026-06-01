package proje;
// Custom Exception: thrown when prerequisite is not met
public class PrerequisiteNotMetException extends Exception {
    public PrerequisiteNotMetException(String message) {
        super(message);
    }
}