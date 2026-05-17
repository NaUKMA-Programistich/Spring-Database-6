package com.programistich.spring

import com.programistich.spring.entity.User
import com.programistich.spring.repository.UserRepository
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import kotlin.test.assertEquals

@SpringBootTest
class UserRepositoryTest {
    @Autowired
    private lateinit var userRepository: UserRepository
    @Test
    fun saveUserAndGet() {
        val user = User(name = "John")
        userRepository.save(user)

        val searchUser = userRepository.findByName("John")
        assertEquals(searchUser?.name, "John")
    }
}