package com.game.JDBC;

import java.sql.Connection;
import java.sql.SQLException;

public class TestConnection {
    public static void main(String[] args) {
        try (Connection connection = DataBaseConnection.getConnection()){
            System.out.println("✅ Підключення успішне!");
            System.out.println("Database: " + connection.getMetaData().getDatabaseProductName());
        }catch (SQLException e){
            System.out.println("❌ Помилка підключення: " + e.getMessage());
        }
    }
}
