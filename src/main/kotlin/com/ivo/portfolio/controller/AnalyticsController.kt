package com.ivo.portfolio.controller

import com.ivo.portfolio.repository.VisitRepository
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/admin")
class AnalyticsController(
    private val visitRepository: VisitRepository
) {

    @GetMapping("/visits")
    fun visits() =
        visitRepository.findAll()

    @GetMapping("/stats")
    fun stats() = mapOf(
        "totalVisits" to visitRepository.count(),
        "uniqueVisitors" to visitRepository.countUniqueVisitors("home")
    )
}