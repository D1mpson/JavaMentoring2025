package com.game.hibernate;

import java.util.*;

public class MockStudentDAO {
    private static List<Student> students = new ArrayList<>();
    private static Long nextId = 1L;

    public void save(Student student) {
        student.setId(nextId++);
        students.add(student);
        System.out.println("✅ Student збережено: " + student.getFullName() + " (ID: " + student.getId() + ")");
    }

    public Student findById(Long id) {
        return students.stream()
                .filter(s -> s.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public List<Student> findAll() {
        return new ArrayList<>(students);
    }

    public void update(Student student) {
        System.out.println("✅ Student оновлено: " + student.getFullName());
    }

    public void delete(Student student) {
        students.removeIf(s -> s.getId() == student.getId());
        System.out.println("✅ Student видалено: " + student.getFullName());
    }

    public List<Student> findByAge(int age) {
        return students.stream()
                .filter(s -> s.getAge() == age)
                .toList();
    }

    public Student findByEmail(String email) {
        return students.stream()
                .filter(s -> s.getEmail().equals(email))
                .findFirst()
                .orElse(null);
    }
}