package com.game.hibernate;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "courses")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "course_name", nullable = false)
    private String courseName;

    private String description;

    private int credits;

    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL)
    private List<Student> students = new ArrayList<>();

    public Course() {
    }

    public Course(long id, String courseName, String description, int credits) {
        this.id = id;
        this.courseName = courseName;
        this.description = description;
        this.credits = credits;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    // Додай в кінець Course класу, після всіх існуючих методів:

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    // Helper методи для підтримки bidirectional зв'язку:
    public void addStudent(Student student) {
        students.add(student);
        student.setCourse(this);  // Встановити зворотний зв'язок
    }

    public void removeStudent(Student student) {
        students.remove(student);
        student.setCourse(null);  // Очистити зворотний зв'язок
    }
}
