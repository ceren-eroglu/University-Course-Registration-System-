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

public class Admin extends User {
    private List<User> managedUsers;

    public Admin(int userId, String name, String email) {
        super(userId, name, email);
        this.managedUsers = new ArrayList<>();
    }

    public List<User> getManagedUsers() {
        return managedUsers;
    }

    public void addUser(User user) {
        if (user == null) {
            System.out.println("User cannot be null.");
            return;
        }

        if (managedUsers.contains(user)) {
            System.out.println("User already exists.");
            return;
        }

        managedUsers.add(user);
        System.out.println("User added successfully: " + user.getName());
    }

    public void removeUser(User user) {
        if (user == null) {
            System.out.println("User cannot be null.");
            return;
        }

        if (managedUsers.remove(user)) {
            System.out.println("User removed successfully: " + user.getName());
        } else {
            System.out.println("User not found.");
        }
    }
    public void addStudent(UniversitySystem system, Student student) {
    if (student != null) {
        system.getStudents().add(student);
        System.out.println("Student added by admin.");
    }
}

public void removeStudent(UniversitySystem system, Student student) {
    system.getStudents().remove(student);
    System.out.println("Student removed by admin.");
}

public void addProfessor(UniversitySystem system, Professor professor) {
    system.getProfessors().add(professor);
    System.out.println("Professor added.");
}

    public void manageCourse(Course course) {
        if (course == null) {
            System.out.println("Course cannot be null.");
            return;
        }

        System.out.println("Managing course: " + course.getCourseName());
    }
//displayMenu() overrides abstract method from User
    @Override 
    public void displayMenu() {
        System.out.println("Admin Menu:");
        System.out.println("1. Add User");
        System.out.println("2. Remove User");
        System.out.println("3. Manage Course");
    }
}