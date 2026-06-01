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

public class Department {
    private int departmentId;
    private String departmentName;
    private List<Course> courses;
    private List<Professor> professors;

    public Department(int departmentId, String departmentName) {
        this.departmentId = departmentId;
        this.departmentName = departmentName;
        this.courses = new ArrayList<>();
        this.professors = new ArrayList<>();
    }

    public int getDepartmentId() {
        return departmentId;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public List<Professor> getProfessors() {
        return professors;
    }

    public void addCourse(Course course) {
        if (course == null) {
            System.out.println("Course cant be null.");
            return;
        }

        courses.add(course);
        System.out.println("Course added to department: " + course.getCourseName());
    }

    public void removeCourse(Course course) {
        if (courses.remove(course)) {
            System.out.println("Course removed from department: " + course.getCourseName());
        } else {
            System.out.println("Course not found.");
        }
    }

    public void addProfessor(Professor professor) {
        if (professor == null) {
            System.out.println("Professor cannot be null.");
            return;
        }

        professors.add(professor);
        System.out.println("Professor added: " + professor.getName());
    }

    public void removeProfessor(Professor professor) {
        if (professors.remove(professor)) {
            System.out.println("Professor removed: " + professor.getName());
        } else {
            System.out.println("Professor not found.");
        }
    }

    public void displayDepartmentInfo() {
        System.out.println("----- Department Info -----");
        System.out.println("ID: " + departmentId);
        System.out.println("Name: " + departmentName);

        System.out.println("Courses:");
        for (Course course : courses) {
            System.out.println("- " + course.getCourseName());
        }

        System.out.println("Professors:");
        for (Professor professor : professors) {
            System.out.println("- " + professor.getName());
        }
    }
}