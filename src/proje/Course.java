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

public class Course {
    private int courseId;
    private String courseName;
    private int capacity;
    private List<Student> enrolledStudents; // Composition: Course has a list of Student objects
    private Course prerequisite;
    private Department department;
    private String schedule;

   public Course(int courseId, String courseName, int capacity, Course prerequisite, String schedule, Department department) {
    this.courseId = courseId;
    this.courseName = courseName;
    this.capacity = capacity;
    this.prerequisite = prerequisite;
    this.schedule = schedule;
    this.department = department;
    this.enrolledStudents = new ArrayList<>();
}
    public int getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public int getCapacity() {
        return capacity;
    }

    public List<Student> getEnrolledStudents() {
        return enrolledStudents;
    }

    public Course getPrerequisite() {
        return prerequisite;
    }

    public String getSchedule() {
        return schedule;
    }
    public Department getDepartment() {
    return department;
}

    public boolean isFull() {
        return enrolledStudents.size() >= capacity;
    }
    public void setPrerequisite(Course prerequisite) {
    this.prerequisite = prerequisite;
}

    public void addStudent(Student student) {
        if (student == null) {
            System.out.println("Student cant be null.");
            return;
        }

        if (isFull()) {
            System.out.println("Course is full.");
            return;
        }

        if (enrolledStudents.contains(student)) {
            System.out.println("Student already enrolled.");
            return;
        }

        enrolledStudents.add(student);
        System.out.println("Student added to course: " + student.getName());
    }

    public void removeStudent(Student student) {
        if (student == null) {
            System.out.println("Student cannot be null.");
            return;
        }

        if (enrolledStudents.remove(student)) {
            System.out.println("Student removed from course: " + student.getName());
        } else {
            System.out.println("Student not found in course.");
        }
    }
}
