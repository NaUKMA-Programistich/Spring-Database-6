package com.programistich.spring.repository

import com.programistich.spring.entity.Address
import com.programistich.spring.entity.User
import com.programistich.spring.entity.toUser
import org.springframework.jdbc.core.JdbcTemplate
import org.springframework.jdbc.core.SqlParameter
import org.springframework.stereotype.Component
import java.sql.Types

@Component
class AddressRepository(
    private val jdbcTemplate: JdbcTemplate
) {
    fun addAddress(address: Address, userId: Long) {
        jdbcTemplate.update(
            "INSERT INTO address (city, user_id) VALUES (?, ?)",
            address.city,
            userId
        )
    }

    fun findUserByCity(city: String): List<User> {
        return jdbcTemplate.query(
            "SELECT * FROM users WHERE id IN (SELECT user_id FROM address WHERE city = ?)",
            { rs, _ -> rs.toUser() },
            city
        )
    }

    fun getCountCityAndUser(city: String, name: String): Int? {
        val parameters = listOf(SqlParameter(Types.NVARCHAR))

        val result: Map<String, Any> = jdbcTemplate.call({
            val callableStatement = it.prepareCall("{call count_address_by_name_and_user_name(?, ?)}")
            callableStatement.setString(1, city)
            callableStatement.setString(2, name)
            callableStatement
        }, parameters)
        return (((result["#result-set-1"] as ArrayList<*>?)!![0] as Map<*, *>)["result"] as Int?)

    }
}