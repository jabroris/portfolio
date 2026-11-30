package com.ivo.portfolio.repository

import com.ivo.portfolio.domain.Visit
import org.springframework.data.jpa.repository.JpaRepository

interface VisitRepository : JpaRepository<Visit, Long> {}