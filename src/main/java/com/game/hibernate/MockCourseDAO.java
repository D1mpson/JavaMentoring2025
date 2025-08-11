package com.game.hibernate;

import java.util.*;

public class MockCourseDAO {
    private static List<Course> courses = new ArrayList<>();
    private static Long nextId = 1L;

    public void save(Course course) {
        course.setId(nextId++);
        courses.add(course);

        // Cascade save для студентів
        for (Student student : course.getStudents()) {
            if (student.getId() == 0) {  // Новий студент
                MockStudentDAO mockStudentDAO = new MockStudentDAO();
                mockStudentDAO.save(student);
            }
        }

        System.out.println("✅ Course збережено: " + course.getCourseName() +
                " з " + course.getStudents().size() + " студентами");
    }

    public Course findById(Long id) {
        return courses.stream()
                .filter(c -> c.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public List<Course> findAll() {
        return new ArrayList<>(courses);
    }
}