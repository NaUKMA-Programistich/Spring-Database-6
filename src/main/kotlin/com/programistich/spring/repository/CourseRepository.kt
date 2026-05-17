package com.programistich.spring.repository

import com.programistich.spring.index.Course
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface CourseRepository: JpaRepository<Course, Long> {
    fun findByName(name: String): Course?

    fun findByDescriptionContaining(description: String): List<Course>

    fun findByPriceLessThanEqual(price: Int): List<Course>
}