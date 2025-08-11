package com.game.spring.repository;

import com.game.spring.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class UserRepository {

    @Autowired
    JdbcTemplate jdbcTemplate;

    public void saveUser(User user) {
        String sql = "INSERT INTO users (name, email, age, category) VALUES (?, ?, ?)";
        jdbcTemplate.update(sql, user.getName(), user.getEmail(), user.getAge(), user.getCategory());
    }

    public void updateUser(User user) {
        String sql = "UPDATE users SET name = ?, email = ?, age = ?, category = ? WHERE id = ?";
        jdbcTemplate.update(sql, user.getName(), user.getEmail(), user.getAge(), user.getId(), user.getCategory());
    }

    public void deleteUser(long id) {
        String sql = "DELETE FROM users WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }

    public User findById(long id) {
        String sql = "SELECT id, name, email, age, category FROM users WHERE id = ?";
        return jdbcTemplate.queryForObject(sql, new UserRowMapper(), id);
    }

    public List<User> findAll() {
        String sql = "SELECT id, name, email, age, category FROM users";
        return jdbcTemplate.query(sql, new UserRowMapper());
    }

    // Оновити категорію користувача
    public void addToCategory(Long userId, String newCategory) {
        String sql = "UPDATE users SET category = ? WHERE id = ?";
        jdbcTemplate.update(sql, newCategory, userId);
    }

    // Або видалити категорію (зробити NULL)
    public void removeFromCategory(Long userId) {
        String sql = "UPDATE users SET category = NULL WHERE id = ?";
        jdbcTemplate.update(sql, userId);
    }

    public static class UserRowMapper implements RowMapper<User> {
        @Override
        public User mapRow(ResultSet rs, int rowNum) throws SQLException {
            User user = new User();
            user.setId(rs.getLong("id"));
            user.setName(rs.getString("name"));
            user.setEmail(rs.getString("email"));
            user.setAge(rs.getInt("age"));
            return user;
        }
    }
}
