package com.cricinfo.helper;

import jakarta.annotation.PostConstruct;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
public class DbStartupCheck {

    private final JdbcTemplate jdbcTemplate;

    public DbStartupCheck(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @PostConstruct
    public void checkDb() {
        jdbcTemplate.execute("SELECT 1");
        System.out.println("✅ Database connection is OK");
    }
}

