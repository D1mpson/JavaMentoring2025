package com.game.hibernate;

public class TestRelations {
    public static void main(String[] args) {
        CourseDAO courseDAO = new CourseDAO();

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

        // Зберегти курс (cascade збереже і студентів!)
        courseDAO.save(javaCourse);

        System.out.println("Курс зі студентами створено!");
        HibernateUtil.shutdown();
    }
}
