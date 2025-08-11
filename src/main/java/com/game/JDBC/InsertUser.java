package com.game.JDBC;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InsertUser {

    public static void main(String[] args) {
        String insertSQL = "INSERT INTO users (name, email, age) VALUES (?, ?, ?)";

        try (Connection connection = DataBaseConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(insertSQL)){

            statement.setString(1, "Діма");
            statement.setString(2, "dima@gmail.com");
            statement.setInt(3, 27);

            int rowsAffected = statement.executeUpdate();
            System.out.println("✅ Додано " + rowsAffected + " користувача: Діма");

            statement.setString(1, "Софія");
            statement.setString(2, "sonya@gmail.com");
            statement.setInt(3, 26);

            rowsAffected = statement.executeUpdate();
            System.out.println();
            System.out.println("✅ Додано " + rowsAffected + " користувача: Софія");
        }
        catch (SQLException e) {
            System.out.println("❌ Помилка вставки: " + e.getMessage());
        }

    }
}