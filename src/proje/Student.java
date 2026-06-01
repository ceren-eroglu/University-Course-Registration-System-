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


//Inheritance: Student extends User
public class Student extends User implements Enrollable {
    private List<Course> enrolledCourses;
    private double gpa;
    private String academicStanding;

    public Student(int userId, String name, String email, double gpa, String academicStanding) {
        super(userId, name, email);
        this.enrolledCourses = new ArrayList<>();
        this.gpa = gpa;
        this.academicStanding = academicStanding;
    }

    public List<Course> getEnrolledCourses() {
        return enrolledCourses;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        if (gpa >= 0.0 && gpa <= 4.0) {
            this.gpa = gpa;
        }
    }

    public String getAcademicStanding() {
        return academicStanding;
    }

    public void setAcademicStanding(String academicStanding) {
        if (academicStanding != null && !academicStanding.trim().isEmpty()) {
            this.academicStanding = academicStanding;
        }
    }

    @Override
    public void enrollCourse(Course course) {
        if (course == null) {
            System.out.println("Course cannot be null.");
            return;
        }

        if (enrolledCourses.contains(course)) {
            System.out.println("You are already enrolled in this course.");
            return;
        }

        enrolledCourses.add(course);
        System.out.println("Course added successfully: " + course.getCourseName());
    }

    @Override
    public void dropCourse(Course course) {
        if (course == null) {
            System.out.println("Course cannot be null.");
            return;
        }

        if (enrolledCourses.remove(course)) {
            System.out.println("Course dropped successfully: " + course.getCourseName());
        } else {
            System.out.println("You are not enrolled in this course.");
        }
    }

    public void viewTranscript() {
        System.out.println("----- Transcript -----");
        System.out.println("Student: " + getName());
        System.out.println("GPA: " + gpa);
        System.out.println("Academic Standing: " + academicStanding);

        if (enrolledCourses.isEmpty()) {
            System.out.println("No enrolled courses.");
        } else {
            System.out.println("Enrolled Courses:");
            for (Course course : enrolledCourses) {
                System.out.println("- " + course.getCourseName());
            }
        }
    }

    @Override
    public void displayMenu() {
        System.out.println("Student Menu:");
        System.out.println("1. Enroll Course");
        System.out.println("2. Drop Course");
        System.out.println("3. View Transcript");
    }
}
