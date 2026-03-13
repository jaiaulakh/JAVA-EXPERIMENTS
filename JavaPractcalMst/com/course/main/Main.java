package com.course.main;

import com.course.exception.CourseFullException;
import com.course.exception.CourseNotFoundException;
import com.course.model.Course;
import com.course.model.Student;
import com.course.service.CourseService;

import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        CourseService service = new CourseService();

        try {
            Course c1 = new Course(101, "Java Basics", 2, 0);
            Course c2 = new Course(102, "Data Structures", 1, 0);

            service.addCourse(c1);
            service.addCourse(c2);

            Student s1 = new Student(1, "Aman");
            Student s2 = new Student(2, "Riya");
            Student s3 = new Student(3, "Kabir");

            service.enrollStudent(101, s1);
            service.enrollStudent(101, s2);

            service.enrollStudent(101, s3);

            service.enrollStudent(999, s1);

        } catch (CourseNotFoundException | CourseFullException e) {
            System.out.println("Enrollment Error: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("File Error: " + e.getMessage());
        }

        try {
            service.viewCourses();
        } catch (IOException e) {
            System.out.println("File Error while viewing courses: " + e.getMessage());
        }
    }
}
