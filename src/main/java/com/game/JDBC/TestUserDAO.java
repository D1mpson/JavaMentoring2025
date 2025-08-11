package com.game.JDBC;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class TestUserDAO {

    private User user;
    private UserDAO userDAO;

    public static void main(String[] args) {
        // Твій код тут - хоча б початок
        System.out.println("=== СТВОРЕННЯ ТАБЛИЦІ ===");
        createUsersTable();
        System.out.println();

        User user1 = new User(1, "Діма", "email@email.com", 22);
        User user2 = new User(2, "Соня", "email1@email.com", 23);
        System.out.println("Створено: \n" + user1.getName() + ",\n" + user2.getName());
        System.out.println();

        UserDAO userDAO = new UserDAO();

        userDAO.saveUser(user1);
        userDAO.saveUser(user2);
        System.out.println("Збережено: \n" + user1.getName() + ",\n" + user2.getName());
        System.out.println();

        userDAO.findById(user1.getId());
        userDAO.findById(user2.getId());
        System.out.println("Знайдено: \n" + user1.getName() + ",\n" + user2.getName());
        System.out.println();

        System.out.println("Всі користувачі" + userDAO.findAll().toString());
        System.out.println();

        user1.setAge(23);
        userDAO.update(user1);
        System.out.println("Оновлено користувача: " + user1.getName());
        System.out.println();

        userDAO.delete(user2);
        System.out.println("Видалено користувача: " + user2.getName());
        System.out.println();
    }

    private static void createUsersTable() {
        String sql = """
        CREATE TABLE users (
            id BIGINT AUTO_INCREMENT PRIMARY KEY,
            name VARCHAR(100) NOT NULL,
            email VARCHAR(150) UNIQUE NOT NULL,
            age INT,
            created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
        )
        """;

        try (Connection conn = DataBaseConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.executeUpdate(sql);
            System.out.println("✅ Таблиця створена!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
