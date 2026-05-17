package com.programistich.spring.repository

import com.programistich.spring.entity.User
import org.springframework.jdbc.core.JdbcTemplate
import org.springframework.stereotype.Component
import com.programistich.spring.entity.toUser

@Component
class UserRepository(
    private val jdbcTemplate: JdbcTemplate
) {
    fun findByName(name: String): User? {
        return jdbcTemplate.query(
            "SELECT * FROM users WHERE name = ?",
            { rs, _ -> rs.toUser() },
            name
        ).firstOrNull()
    }

    fun save(user: User) {
        jdbcTemplate.update(
            "INSERT INTO users (name) VALUES (?)",
            user.name
        )
    }
}