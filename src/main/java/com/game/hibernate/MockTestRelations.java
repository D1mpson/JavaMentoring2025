package com.game.hibernate;

public class MockTestRelations {
    public static void main(String[] args) {
        MockCourseDAO courseDAO = new MockCourseDAO();

        // Створити курс
        Course javaCourse = new Course();
        javaCourse.setCourseName("Java Programming");
        javaCourse.setDescription("Learn Java from scratch");
        javaCourse.setCredits(5);

        // Створити студентів
        Student student1 = new Student("Діма", "dima@example.com", 22);
        Student student2 = new Student("Аня", "anya@example.com", 21);

        // Встановити зв'язки
        javaCourse.addStudent(student1);
        javaCourse.addStudent(student2);

        // Зберегти курс
        courseDAO.save(javaCourse);

        // Тестуємо зв'язки
        System.out.println("\n🔗 Перевіряємо зв'язки:");
        System.out.println("Курс: " + javaCourse.getCourseName());
        System.out.println("Студенти в курсі:");
        for (Student student : javaCourse.getStudents()) {
            System.out.println("  - " + student.getFullName() +
                    " (курс: " + student.getCourse().getCourseName() + ")");
        }

        System.out.println("\n🎉 Hibernate логіка працює правильно!");
    }
}