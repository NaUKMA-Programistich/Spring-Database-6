package com.programistich.spring.index

import jakarta.persistence.*

@Entity
@Table(
    indexes = [
        Index(name = "course_name_index", columnList = "name"),
        Index(name = "course_description_index", columnList = "description, price" ),
    ]
)
class Course(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column
    val name: String,
    @Column
    val description: String,
    @Column
    val price: Int
)