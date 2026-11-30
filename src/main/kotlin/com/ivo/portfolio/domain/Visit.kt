package com.ivo.portfolio.domain

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "visits")
data class Visit(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    val page: String,

    val timestamp: LocalDateTime = LocalDateTime.now()
)