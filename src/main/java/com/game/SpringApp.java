package com.game;

import com.game.spring.config.AppConfig;
import com.game.spring.model.User;
import com.game.spring.service.UserService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

public class SpringApp {

    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        // Створити таблицю
        JdbcTemplate jdbcTemplate = context.getBean(JdbcTemplate.class);
        String createTable = """
        CREATE TABLE users (
            id BIGINT AUTO_INCREMENT PRIMARY KEY,
            name VARCHAR(100) NOT NULL,
            email VARCHAR(150) NOT NULL,
            age INT
        )
        """;
        jdbcTemplate.execute(createTable);

        // Тестувати UserService
        UserService userService = context.getBean(UserService.class);
        User user = new User(0, "Діма", "dima@example.com", 25, "Code Maker");
        userService.save(user);

        System.out.println("Spring працює!");
    }
}
