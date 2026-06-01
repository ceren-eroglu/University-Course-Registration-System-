/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proje;

/**
 *
 * @author yarenece
 */
public class Enrollment {
    private Student student;
    private Course course;
    private String status; // Enrolled, Dropped, Waitlisted
    private String grade;

    public Enrollment(Student student, Course course) {
        this.student = student;
        this.course = course;
        this.status = "Enrolled";
        this.grade = "";
    }

    public Student getStudent() {
        return student;
    }

    public Course getCourse() {
        return course;
    }

    public String getStatus() {
        return status;
    }

    public String getGrade() {
        return grade;
    }

    public void setStatus(String status) {
        if (status != null && !status.trim().isEmpty()) {
            this.status = status;
        }
    }

    public void setGrade(String grade) {
        if (grade != null) {
            this.grade = grade;
        }
    }

    public void drop() {
        this.status = "Dropped";
        System.out.println("Student dropped from course: " + course.getCourseName());
    }

    public void assignGrade(String grade) {
        setGrade(grade);
        System.out.println("Grade assigned: " + grade + " for " + student.getName());
    }

    public void printDetails() {
        System.out.println("----- Enrollment Details -----");
        System.out.println("Student: " + student.getName());
        System.out.println("Course: " + course.getCourseName());
        System.out.println("Status: " + status);
        System.out.println("Grade: " + grade);
    }
}