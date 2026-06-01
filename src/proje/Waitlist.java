package proje;

import java.util.LinkedList;
import java.util.Queue;

public class Waitlist {
    private Course course;
    private Queue<Student> waitingStudents; // Composition: Waitlist contains a queue of Student objects

    public Waitlist(Course course) {
        this.course = course;
        this.waitingStudents = new LinkedList<>();
    }

    public Course getCourse() {
        return course;
    }

    public void addToWaitlist(Student student) {
        if (student == null) {
            return;
        }

        if (!waitingStudents.contains(student)) {
            waitingStudents.add(student);
            System.out.println(student.getName() + " added to waitlist for " + course.getCourseName());
        }
    }

    public String getWaitlistInfo() {
        String text = "Waitlist for " + course.getCourseName() + ":\n";

        if (waitingStudents.isEmpty()) {
            text += "No students in waitlist.";
        } else {
            for (Student s : waitingStudents) {
                text += "ID: " + s.getUserId() + " - " + s.getName() + "\n";
            }
        }

        return text;
    }
}