package proje;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileManager {

    public void saveStudentsToFile(List<Student> students, String fileName) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (Student student : students) {
                writer.write(student.getUserId() + "," +
                        student.getName() + "," +
                        student.getEmail() + "," +
                        student.getGpa() + "," +
                        student.getAcademicStanding());
                writer.newLine();
            }
            System.out.println("Students saved successfully.");
        } catch (IOException e) {
            System.out.println("Error while saving students: " + e.getMessage());
        }
    }

    public List<Student> loadStudentsFromFile(String fileName) {
        List<Student> students = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                int userId = Integer.parseInt(data[0].trim());
                String name = data[1].trim();
                String email = data[2].trim();
                double gpa = Double.parseDouble(data[3].trim());
                String academicStanding = data[4].trim();

                students.add(new Student(userId, name, email, gpa, academicStanding));
            }
        } catch (IOException e) {
            System.out.println("Error while loading students: " + e.getMessage());
        }
return students;
    }

    public void saveCoursesToFile(List<Course> courses, String fileName) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (Course course : courses) {
                int prerequisiteId=course.getPrerequisite() != null
                        ? course.getPrerequisite().getCourseId()
                        : -1;

                writer.write(course.getCourseId() + "," +
                        course.getCourseName() + "," +
                        course.getCapacity() + "," +
                        prerequisiteId + "," +
                        course.getSchedule());
                writer.newLine();
            }
            System.out.println("Courses saved successfully.");
        } catch (IOException e) {
            System.out.println("Error while saving courses: " +e.getMessage());
        }
    }

    public List<Course> loadCoursesFromFile(String fileName) {
        List<Course> courses = new ArrayList<>();
        List<String[]> rawData = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] data =line.split(",");
                rawData.add(data);

                int courseId= Integer.parseInt(data[0].trim());
                String courseName = data[1].trim();
                int capacity = Integer.parseInt(data[2].trim());
                String schedule = data[4].trim();

                courses.add(new Course(courseId, courseName, capacity, null, schedule, null));
            }

            for (int i=0; i<rawData.size();i++) {
                int prerequisiteId = Integer.parseInt(rawData.get(i)[3].trim());

                if (prerequisiteId!=-1) {
                    for (Course c: courses) {
                        if (c.getCourseId()==prerequisiteId) {
                            courses.get(i).setPrerequisite(c);
                            break;
                        }
                    }
                }
            }

        } catch (IOException e) {
            System.out.println("Error while loading courses: " + e.getMessage());
        }return courses;
    }

    public void saveEnrollmentsToFile(List<Enrollment> enrollments, String fileName) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (Enrollment e : enrollments) {
                writer.write(e.getStudent().getUserId() + "," +
                        e.getCourse().getCourseId() + "," +
                        e.getStatus() + "," +
                        e.getGrade());
                writer.newLine();
            }
            System.out.println("Enrollments saved successfully.");
        } catch (IOException e) {
            System.out.println("Error while saving enrollments: " + e.getMessage());
        }
    }

    public List<Enrollment> loadEnrollmentsFromFile(String fileName, List<Student> students, List<Course> courses) {
        List<Enrollment> enrollments = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;

            while ((line=reader.readLine()) != null) {
                String[] data = line.split(",");

                int studentId = Integer.parseInt(data[0].trim());
                int courseId = Integer.parseInt(data[1].trim());
                String status = data[2].trim();
                String grade = "";

                if (data.length > 3) {
                    grade = data[3].trim();
                }

                Student foundStudent = null;
                Course foundCourse = null;

                for (Student s : students) {
                    if (s.getUserId() == studentId) {
                        foundStudent = s;
                        break;
                    }
                }

                for (Course c : courses) {
                    if (c.getCourseId() == courseId) {
                        foundCourse = c;
                        break;
                    }
                }

                if (foundStudent != null && foundCourse != null) {
                    Enrollment enrollment = new Enrollment(foundStudent, foundCourse);
                    enrollment.setStatus(status);
                    enrollment.setGrade(grade);
                    enrollments.add(enrollment);
                }
            }

        } catch (IOException e) {
            System.out.println("Error while loading enrollments: " + e.getMessage());
        }

        return enrollments;
    }
}