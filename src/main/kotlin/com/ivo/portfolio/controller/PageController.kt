package com.ivo.portfolio.controller

import com.ivo.portfolio.service.ExperienceService
import com.ivo.portfolio.service.ProfileService
import com.ivo.portfolio.service.SkillService
import com.ivo.portfolio.service.VisitService
import jakarta.servlet.http.Cookie
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.GetMapping
import java.util.Locale
import java.util.UUID

@Controller
class PageController(
    private val profileService: ProfileService,
    private val experienceService: ExperienceService,
    private val skillService: SkillService,
    private val visitService: VisitService
) {

    @GetMapping("/")
    fun home(
        model: Model,
        locale: Locale,
        request: HttpServletRequest,
        response: HttpServletResponse
    ): String {

        // Find or create visitor cookie
        var visitorCookie = request.cookies
            ?.find { it.name == "portfolio_visitor_id" }

        if (visitorCookie == null) {

            visitorCookie = Cookie(
                "portfolio_visitor_id",
                UUID.randomUUID().toString()
            )

            visitorCookie.path = "/"
            visitorCookie.maxAge = 60 * 60 * 24 * 365 // 1 year

            response.addCookie(visitorCookie)
        }

        // Real client IP
        val ipAddress =
            request.getHeader("X-Forwarded-For")
                ?.split(",")
                ?.firstOrNull()
                ?.trim()
                ?: request.remoteAddr

        // Browser information
        val userAgent =
            request.getHeader("User-Agent")

        // Record visit
        visitService.recordVisit(
            page = "home",
            visitorId = visitorCookie.value,
            ipAddress = ipAddress,
            userAgent = userAgent
        )

        model.addAttribute(
            "profile",
            profileService.getProfile(locale)
        )

        model.addAttribute(
            "experiences",
            experienceService.findAll(locale)
        )

        model.addAttribute(
            "skillsByCategory",
            skillService.skillsGroupedByCategory()
        )

        model.addAttribute(
            "visitCount",
            visitService.getVisitCount("home")
        )

        model.addAttribute(
            "uniqueVisitors",
            visitService.getUniqueVisitorCount("home")
        )

        return "home"
    }
}