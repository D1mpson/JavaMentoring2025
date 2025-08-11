package com.game.JDBC;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class CreateTable {
    public static void main(String[] args) {
        String createTableSQL = """
                CREATE TABLE users 
                (
                id BIGINT AUTO_INCREMENT PRIMARY KEY,
                name VARCHAR(100) NOT NULL,
                email VARCHAR(150) UNIQUE NOT NULL,
                age int,
                create_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
                )
                """;

        try (Connection connection = DataBaseConnection.getConnection();
             Statement statement = connection.createStatement()){

            statement.executeUpdate(createTableSQL);
            System.out.println("✅ Таблиця 'users' створена успішно!");
        }
        catch (SQLException e) {
            System.out.println("❌ Помилка створення таблиці: " + e.getMessage());
        }
    }
}
