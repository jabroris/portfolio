package com.ivo.portfolio.service

import com.ivo.portfolio.domain.Visit
import com.ivo.portfolio.repository.VisitRepository
import org.springframework.stereotype.Service

@Service
class VisitService(
    private val visitRepository: VisitRepository
) {
    fun recordVisit(page: String) {
        visitRepository.save(Visit(page = page))
    }

    fun getVisitCount(page: String): Long {
        return visitRepository.count()
    }
}