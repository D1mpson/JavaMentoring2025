package com.game.JDBC;

import java.sql.*;

public class CompleteExample { //H2 база даних Працює поки працює програма

    public static void main(String[] args) {

        // SQL для створення таблиці
        String createTableSQL = """
            CREATE TABLE users (
                id BIGINT AUTO_INCREMENT PRIMARY KEY,
                name VARCHAR(100) NOT NULL,
                email VARCHAR(150) UNIQUE NOT NULL,
                age INT,
                created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
            )
            """;

        // SQL для вставки даних
        String insertSQL = "INSERT INTO users (name, email, age) VALUES (?, ?, ?)";

        try (Connection connection = DataBaseConnection.getConnection()) {

            // 1. Створюємо таблицю
            try (Statement createStatement = connection.createStatement()) {
                createStatement.executeUpdate(createTableSQL);
                System.out.println("✅ Таблиця створена!");
            }

            // 2. Додаємо користувачів
            try (PreparedStatement insertStatement = connection.prepareStatement(insertSQL)) {

                // Діма
                insertStatement.setString(1, "Діма");
                insertStatement.setString(2, "dima@gmail.com");
                insertStatement.setInt(3, 27);  // ← setInt для age!

                int rows1 = insertStatement.executeUpdate();
                System.out.println("✅ Додано " + rows1 + " користувача: Діма");

                // Софія
                insertStatement.setString(1, "Софія");
                insertStatement.setString(2, "sonya@gmail.com");
                insertStatement.setInt(3, 26);  // ← setInt для age!

                int rows2 = insertStatement.executeUpdate();
                System.out.println("✅ Додано " + rows2 + " користувача: Софія");
            }

            // 3. читаємо всіх користувачів
            System.out.println("\n📋 Список всіх користувачів:");
            readAllUsers(connection);

            // 4. знаходимо користувача за ID
            System.out.println("\n🔍 Пошук користувача з ID = 1:");
            findUserById(connection, 1L);

            // 5. Оновлюємо користувача
            System.out.println("\n🔄 Оновлюємо вік Діми на 28:");
            updateUserAge(connection, 1L, 28);

            // 6. Перевіряємо оновлення
            System.out.println("\n📋 Після оновлення:");
            findUserById(connection, 1L);

            // 7. Видаляємо користувача
            System.out.println("\n🗑️ Видаляємо Софію (ID=2):");
            deleteUser(connection, 2L);

            // 8. Перевіряємо що залишилося
            System.out.println("\n📋 Фінальний список:");
            readAllUsers(connection);

        } catch (SQLException e) {
            System.out.println("❌ Помилка: " + e.getMessage());
        }
    }


    public static void readAllUsers(Connection connection) throws SQLException {
        String selectSQL = "SELECT id, name, email, age, created_at FROM users";

        try (Statement selectStatement = connection.createStatement();
             ResultSet resultSet = selectStatement.executeQuery(selectSQL)) {

            while (resultSet.next()) {
                long id = resultSet.getLong("id");
                String name = resultSet.getString("name");
                String email = resultSet.getString("email");
                int age = resultSet.getInt("age");
                Timestamp createdAt = resultSet.getTimestamp("created_at");

                System.out.println("ID: " + id + ", Ім'я: " + name +
                        ", Email: " + email + ", Вік: " + age +
                        ", Створено: " + createdAt);
            }
        }
    }

    public static void findUserById(Connection connection, long id) throws SQLException {
        String selectSQL = "SELECT id, name, email, age FROM users WHERE id = ?";

        try (PreparedStatement selectStatement = connection.prepareStatement(selectSQL)) {
            selectStatement.setLong(1, id);

            try (ResultSet resultSet = selectStatement.executeQuery()) {
                if (resultSet.next()) {
                    String name = resultSet.getString("name");
                    String email = resultSet.getString("email");
                    int age = resultSet.getInt("age");

                    System.out.println("Знайдено: " + name + " (" + email + "), вік: " + age);
                }
                else {
                    System.out.println("Користувача з ID " + id + " не знайдено");
                }
            }
        }
    }

    private static void updateUserAge(Connection connection, Long id, int newAge) throws SQLException {
        String updateSQL = "UPDATE users SET age = ? WHERE id = ?";

        try (PreparedStatement statement = connection.prepareStatement(updateSQL)) {
            statement.setInt(1, newAge);
            statement.setLong(2, id);

            int rows1 = statement.executeUpdate();

            if(rows1 > 0){
                System.out.println("✅ Оновлено " + rows1 + " користувача");
            } else {
                System.out.println("❌ Користувача не знайдено");
            }
        }
    }

    private static void deleteUser(Connection connection, Long id) throws SQLException {
        String deleteSQL = "DELETE FROM users WHERE id = ?";

        try (PreparedStatement statement = connection.prepareStatement(deleteSQL)) {
            statement.setLong(1, id);
            int rows1 = statement.executeUpdate();
            if(rows1 > 0){
                System.out.println("✅ Видалено " + rows1 + " користувача");
            } else {
                System.out.println("❌ Користувача не знайдено");
            }
        }
    }



}
