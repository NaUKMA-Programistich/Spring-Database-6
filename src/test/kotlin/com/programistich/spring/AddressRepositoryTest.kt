package com.programistich.spring

import com.programistich.spring.entity.Address
import com.programistich.spring.entity.User
import com.programistich.spring.repository.AddressRepository
import com.programistich.spring.repository.UserRepository
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import kotlin.test.BeforeTest
import kotlin.test.assertEquals

@SpringBootTest
class AddressRepositoryTest {
    @Autowired
    private lateinit var addressRepository: AddressRepository
    @Autowired
    private lateinit var userRepository: UserRepository

    @BeforeTest
    fun clearDatabase() {
        userRepository.save(User(name = "John"))
        val searchUserFirst = userRepository.findByName("John") ?: return

        userRepository.save(User(name = "Alex"))
        val searchUserSecond = userRepository.findByName("Alex") ?: return

        userRepository.save(User(name = "Alex123"))
        val searchUserThird = userRepository.findByName("Alex") ?: return


        addressRepository.addAddress(Address(city = "Warsaw"), searchUserFirst.id)
        addressRepository.addAddress(Address(city = "Warsaw"), searchUserSecond.id)
        addressRepository.addAddress(Address(city = "Warsaw"), searchUserThird.id)
        addressRepository.addAddress(Address(city = "Kiev"), searchUserFirst.id)
        addressRepository.addAddress(Address(city = "Kiev"), searchUserThird.id)
    }

    @Test fun saveUserAndGet() {
        val users = addressRepository.findUserByCity("Warsaw")
        assertEquals(2, users.size)
    }

    @Test fun getCountOfCityAndUser() {
        val count = addressRepository.getCountCityAndUser("Warsaw", "Alex")
        assertEquals(4, count)
    }
}