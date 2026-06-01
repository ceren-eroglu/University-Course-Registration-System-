/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proje;

/**
 *
 * @author yarenece
 */
import java.util.ArrayList;
import java.util.List;

public class Transcript {
    private Student student;
    private List<Enrollment> enrollments;
    private double gpa;

    public Transcript(Student student) {
        this.student = student;
        this.enrollments = new ArrayList<>();
        this.gpa = 0.0;
    }

    public Student getStudent() {
        return student;
    }

    public List<Enrollment> getEnrollments() {
        return enrollments;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        if (gpa >= 0.0 && gpa <= 4.0) {
            this.gpa = gpa;
        }
    }

    public void addEnrollment(Enrollment enrollment) {
        if (enrollment != null) {
            enrollments.add(enrollment);
        }
    }

    public void removeEnrollment(Enrollment enrollment) {
        enrollments.remove(enrollment);
    }

    public void printTranscript() {
        System.out.println("----- Transcript -----");
        System.out.println("Student: " + student.getName());
        System.out.println("GPA: " + gpa);

        if (enrollments.isEmpty()) {
            System.out.println("No enrollment records found.");
        } else {
            for (Enrollment enrollment : enrollments) {
                System.out.println("Course: " + enrollment.getCourse().getCourseName()
                        + " | Status: " + enrollment.getStatus()
                        + " | Grade: " + enrollment.getGrade());
            }
        }
    }
}