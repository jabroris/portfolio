package com.ivo.portfolio.repository

import com.ivo.portfolio.domain.Visit
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import java.time.LocalDateTime

interface VisitRepository : JpaRepository<Visit, Long> {
    fun countByPage(page: String): Long

    fun existsByVisitorIdAndPageAndTimestampAfter(
        visitorId: String,
        page: String,
        timestamp: LocalDateTime
    ): Boolean

    fun existsByVisitorId(visitorId: String): Boolean

    @Query(
        """
    SELECT COUNT(DISTINCT v.visitorId)
    FROM Visit v
    WHERE v.page = :page
    """
    )
    fun countUniqueVisitors(page: String): Long

}