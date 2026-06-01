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

public class Professor extends User implements Graded {
    private List<Course> coursesTeaching;

    public Professor(int userId, String name, String email) {
        super(userId, name, email);
        this.coursesTeaching = new ArrayList<>();
    }

    public List<Course> getCoursesTeaching() {
        return coursesTeaching;
    }

    public void createCourse(Course course) {
        if (course == null) {
            System.out.println("Course cannot be null.");
            return;
        }

        coursesTeaching.add(course);
        System.out.println("Course created: " + course.getCourseName());
    }

    @Override
    public void assignGrade(Student student, Course course, String grade) {
        if (student == null || course == null || grade == null) {
            System.out.println("Invalid input for grading.");
            return;
        }

        boolean isEnrolled = course.getEnrolledStudents().contains(student);

        if (!isEnrolled) {
            System.out.println("Student is not enrolled in this course.");
            return;
        }

        System.out.println("Grade " + grade + " assigned to " + student.getName()
                + " for course " + course.getCourseName());
    }

    public void viewStudents(Course course) {
        if (course == null) {
            System.out.println("Course cannot be null.");
            return;
        }

        System.out.println("Students in " + course.getCourseName() + ":");
        for (Student student : course.getEnrolledStudents()) {
            System.out.println("- " + student.getName());
        }
    }

    @Override
    public void displayMenu() {
        System.out.println("Professor Menu:");
        System.out.println("1. Create Course");
        System.out.println("2. Assign Grade");
        System.out.println("3. View Students");
    }
}