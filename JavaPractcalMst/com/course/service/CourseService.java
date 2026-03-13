package com.course.service;

import com.course.exception.CourseFullException;
import com.course.exception.CourseNotFoundException;
import com.course.model.Course;
import com.course.model.Student;

import java.io.*;
import java.util.ArrayList;



import java.util.List;

public class CourseService {
    private final List<Course> courses = new ArrayList<>();
    private final String fileName = "courses.txt";

    public void addCourse(Course c) throws IOException {
        courses.add(c);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, true))) {
            writer.write("COURSE ADDED -> ID: " + c.getCourseId() + ", Name: " + c.getCourseName()
                    + ", Max Seats: " + c.getMaxSeats() + ", Enrolled: " + c.getEnrolledStudents());
            writer.newLine();
        }
    }

    public void enrollStudent(int courseId, Student s)
            throws CourseNotFoundException, CourseFullException, IOException {

        Course foundCourse = null;

        for (Course c : courses) {
            if (c.getCourseId() == courseId) {
                foundCourse = c;
                break;
            }
        }

        if (foundCourse == null) {
            throw new CourseNotFoundException("Course with ID " + courseId + " not found.");
        }

        if (foundCourse.getEnrolledStudents() >= foundCourse.getMaxSeats()) {
            throw new CourseFullException("Course " + foundCourse.getCourseName() + " is full.");
        }

        foundCourse.setEnrolledStudents(foundCourse.getEnrolledStudents() + 1);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, true))) {
            writer.write("ENROLLMENT -> Course ID: " + foundCourse.getCourseId() + ", Student ID: "
                    + s.getStudentId() + ", Student Name: " + s.getStudentName());
            writer.newLine();
        }
    }

    public void viewCourses() throws IOException {
        System.out.println("\nCurrent Course Details:");
        for (Course c : courses) {
            c.displayCourse();
        }

        File file = new File(fileName);
        if (!file.exists()) {
            System.out.println("\nNo file records found yet.");
            return;
        }

        System.out.println("\nFile Records from courses.txt:");
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        }
    }
}
