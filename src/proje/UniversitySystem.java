package proje;

import java.util.ArrayList;
import java.util.List;

public class UniversitySystem {
    private List<Student> students;
    private List<Course> courses;
    private List<Professor> professors;
    private List<Department> departments;
    private List<Enrollment> enrollments;
    private List<Waitlist> waitlists;
    private FileManager fileManager;
    
    // Composition: UniversitySystem contains Students, Courses, Enrollments, Waitlists

    public UniversitySystem() {
        students = new ArrayList<>();
        courses = new ArrayList<>();
        professors = new ArrayList<>();
        departments = new ArrayList<>();
        enrollments = new ArrayList<>();
        waitlists = new ArrayList<>();
        fileManager = new FileManager();
    }

    public List<Student> getStudents() {
        return students;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public List<Enrollment> getEnrollments() {
        return enrollments;
    }

    public void addStudent(Student student) {
        if (student != null) {
            students.add(student);
        }
    }

    // Method Overloading: same method name (addStudent) with different parameter lists
    public void addStudent(int userId, String name, String email, double gpa, String academicStanding) {
        Student student = new Student(userId, name, email, gpa, academicStanding);
        addStudent(student);
    }

    public void addCourse(Course course) {
        if (course != null) {
            courses.add(course);
            waitlists.add(new Waitlist(course));
        }
    }

    // Method Overloading
    public void addCourse(int courseId, String courseName, int capacity, Course prerequisite, String schedule, Department department) {
    Course course = new Course(courseId, courseName, capacity, prerequisite, schedule, department);
    addCourse(course);
}

    public Waitlist findWaitlistByCourse(Course course) {
        for (Waitlist waitlist : waitlists) {
            if (waitlist != null && waitlist.getCourse() == course) {
                return waitlist;
            }
        }
        return null;
    }

    public boolean enrollStudent(Student student, Course course)
            throws PrerequisiteNotMetException, CourseFullException, ScheduleConflictException {

        if (student == null || course == null) {
            return false;
        }

        if (student.getEnrolledCourses().contains(course)) {
            return false;
        }

        
        if (course.getPrerequisite() != null) {
            boolean hasPrerequisite = false;

            for (Course c : student.getEnrolledCourses()) {
                if (c.getCourseId() == course.getPrerequisite().getCourseId()) {
                    hasPrerequisite = true;
                    break;
                }
            }

            if (!hasPrerequisite) {
                throw new PrerequisiteNotMetException(
                        "Prerequisite not met: " + course.getPrerequisite().getCourseName()
                );
            }
        }

        
        if (student.getAcademicStanding().equalsIgnoreCase("Probation")
                && student.getEnrolledCourses().size() >= 4) {
            return false;
        }

        
        for (Course enrolledCourse : student.getEnrolledCourses()) {
            if (enrolledCourse.getSchedule().equalsIgnoreCase(course.getSchedule())) {
                throw new ScheduleConflictException(
                        "Schedule conflict with: " + enrolledCourse.getCourseName()
                );
            }
        }

  
        if (course.isFull()) {
            Waitlist waitlist = findWaitlistByCourse(course);

            if (waitlist != null) {
                waitlist.addToWaitlist(student);
            }

            throw new CourseFullException("Course is full. Student added to waitlist.");
        }

        course.addStudent(student);
        student.enrollCourse(course);
        enrollments.add(new Enrollment(student, course));

        return true;
    }

    public void dropCourse(Student student, Course course) {
        if (student == null || course == null) {
            return;
        }

        student.dropCourse(course);
        course.removeStudent(student);

        for (Enrollment enrollment : enrollments) {
            if (enrollment.getStudent() == student && enrollment.getCourse() == course) {
                enrollment.drop();
                break;
            }
        }
    }
    public void addDepartment(int id, String name) {
    departments.add(new Department(id, name));
}

public List<Department> getDepartments() {
    return departments;
}

    public String getTranscriptText(Student student) {
        String text = "";

        text += "Transcript for " + student.getName() + "\n";
        text += "GPA: " + student.getGpa() + "\n";
        text += "Standing: " + student.getAcademicStanding() + "\n\n";

        boolean found = false;

        for (Enrollment e : enrollments) {
            if (e.getStudent() == student) {
                found = true;
                text += "Course: " + e.getCourse().getCourseName()
                        + " | Status: " + e.getStatus()
                        + " | Grade: " + e.getGrade()
                        + "\n";
            }
        }

        if (!found) {
            text += "No transcript records found.";
        }

        return text;
    }
    public List<Professor> getProfessors() {
    return professors;
}

    public String getWaitlistText(Course course) {
        Waitlist waitlist = findWaitlistByCourse(course);

        if (waitlist == null) {
            return "Waitlist not found.";
        }

        return waitlist.getWaitlistInfo();
    }

    public void saveAllData() {
        fileManager.saveStudentsToFile(students, "students.txt");
        fileManager.saveCoursesToFile(courses, "courses.txt");
        fileManager.saveEnrollmentsToFile(enrollments, "enrollments.txt");
    }

    public void loadAllData() {
        students = fileManager.loadStudentsFromFile("students.txt");
        courses = fileManager.loadCoursesFromFile("courses.txt");
        enrollments = fileManager.loadEnrollmentsFromFile("enrollments.txt", students, courses);

        waitlists = new ArrayList<>();

        for (Course course : courses) {
            waitlists.add(new Waitlist(course));
        }

        for (Enrollment e : enrollments) {
            if (e.getStatus().equalsIgnoreCase("Enrolled")) {
                e.getStudent().enrollCourse(e.getCourse());
                e.getCourse().addStudent(e.getStudent());
            }
        }
    }
}