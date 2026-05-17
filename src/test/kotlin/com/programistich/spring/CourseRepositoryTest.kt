package com.programistich.spring

import com.programistich.spring.index.Course
import com.programistich.spring.repository.CourseRepository
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import kotlin.test.BeforeTest
import kotlin.test.assertEquals
import kotlin.test.assertTrue

@SpringBootTest
class CourseRepositoryTest {
    @Autowired private lateinit var courseRepository: CourseRepository

    @BeforeTest fun setup() {
        courseRepository.deleteAll()

        val courseFirst = Course(name = "Test", description = "Test desc", price = 100)
        val courseSecond = Course(name = "Test2", description = "Test2 desc", price = 200)
        val courseThird = Course(name = "Custom", description = "Custom", price = 50)
        courseRepository.saveAll(listOf(courseFirst, courseSecond, courseThird))
    }

    @Test fun `find by name`() {
        val course = courseRepository.findByName("Test")
        assertTrue(course != null)

        assertEquals(course.description , "Test desc")
    }

    @Test fun `find by description like`() {
        val courses = courseRepository.findByDescriptionContaining("Test")
        assertTrue(courses.isNotEmpty())
        assertEquals(courses.size, 2)
    }

    @Test fun `find by price less than equal`() {
        val courses = courseRepository.findByPriceLessThanEqual(100)
        assertTrue(courses.isNotEmpty())
        assertEquals(courses.size, 2)
    }
}