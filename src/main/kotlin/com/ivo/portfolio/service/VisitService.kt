package com.ivo.portfolio.service

import com.ivo.portfolio.domain.Visit
import com.ivo.portfolio.repository.VisitRepository
import org.springframework.stereotype.Service
import java.time.LocalDateTime

@Service
class VisitService(
    private val visitRepository: VisitRepository
) {
    fun recordVisit(
        page: String,
        visitorId: String,
        ipAddress: String?,
        userAgent: String?
    ) {

        val oneHourAgo = LocalDateTime.now().minusHours(1)

        val alreadyRecorded =
            visitRepository.existsByVisitorIdAndPageAndTimestampAfter(
                visitorId = visitorId,
                page = page,
                timestamp = oneHourAgo
            )

        if (alreadyRecorded) {
            return
        }

        visitRepository.save(
            Visit(
                page = page,
                visitorId = visitorId,
                ipAddress = ipAddress,
                userAgent = userAgent
            )
        )
    }

    fun getVisitCount(page: String): Long {
        return visitRepository.countByPage(page)
    }

    fun getUniqueVisitorCount(
        page: String
    ): Long =
        visitRepository.countUniqueVisitors(page)
}