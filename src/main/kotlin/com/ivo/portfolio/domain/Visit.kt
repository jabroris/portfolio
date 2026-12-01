package com.ivo.portfolio.domain

import java.time.LocalDateTime
import jakarta.persistence.*

@Entity
@Table(name = "visits")
data class Visit(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    val page: String,

    val ipAddress: String?,

    val userAgent: String?,

    val visitorId: String,

    val timestamp: LocalDateTime = LocalDateTime.now()
)