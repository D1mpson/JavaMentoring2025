package com.game.JDBC;

import com.game.hibernate.Student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {

    public void saveUser(User user) {
        String sql = "INSERT INTO users (name, email, age) VALUES (?, ?, ?)";

        try (Connection connection = DataBaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, user.getName());    // Параметр 1 → name
            statement.setString(2, user.getEmail());   // Параметр 2 → email
            statement.setInt(3, user.getAge());        // Параметр 3 → age (setInt!)

            int rowsAffected = statement.executeUpdate();
            System.out.println("✅ Збережено " + rowsAffected + " користувача");

        } catch (SQLException e) {
            System.out.println("❌ Помилка збереження: " + e.getMessage());
        }
    }

    public User findById(Long id) {
        String sql = "SELECT * FROM users WHERE id = ?";

        try (Connection connection = DataBaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setLong(1, id); // 🛠 виправлено

            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                String name = resultSet.getString("name");
                String email = resultSet.getString("email");
                int age = resultSet.getInt("age");

                return new User(id, name, email, age);
            } else {
                System.out.println("❌ Користувача з id " + id + " не знайдено.");
            }

        } catch (SQLException e) {
            System.out.println("❌ Помилка пошуку: " + e.getMessage());
        }

        return null;
    }

    public List<User> findAll() {
        List<User> users = new ArrayList<>();
        String sql = "SELECT * FROM users";

        try (Connection connection = DataBaseConnection.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)){

            while (resultSet.next()){
                User user = new User(resultSet.getLong("id"),
                        resultSet.getString("name"),
                        resultSet.getString("email"),
                        resultSet.getInt("age"));
                users.add(user);
            }
        }catch (SQLException e) {
            e.printStackTrace();
        }
        return users;
    }

    public void update(User user) {
        String sql = "UPDATE users SET name = ?, email = ?, age = ? WHERE id = ?";

        try (Connection connection = DataBaseConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)){

            statement.setString(1, user.getName());
            statement.setString(2, user.getEmail());
            statement.setInt(3, user.getAge());
            statement.setLong(4, user.getId());

            int rowsAffected = statement.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Успішно оновлено");
            }else {
                System.out.println("Користувача не знайдено");
            }

        }catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void delete(User user) {
        String sql = "DELETE FROM users WHERE id = ?";

        try (Connection connection = DataBaseConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)){

            statement.setLong(1, user.getId());

            int rowsAffected = statement.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Видалено");
            }else {
                System.out.println("Користувача не знайдено");
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
    }


}
