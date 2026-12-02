package com.ivo.portfolio.service

import com.ivo.portfolio.domain.Visit
import org.springframework.context.annotation.Profile
import org.springframework.mail.SimpleMailMessage
import org.springframework.mail.javamail.JavaMailSender
import org.springframework.stereotype.Service

@Service
@Profile("gcp")
class EmailService(
    private val mailSender: JavaMailSender
) {

    fun sendVisitorNotification(
        visit: Visit
    ) {

        val message = SimpleMailMessage()

        message.setTo("ivanovthegreat11@gmail.com")

        message.subject =
            "New Portfolio Visitor"

        message.text =
            """
            Page: ${visit.page}

            IP: ${visit.ipAddress}

            Visitor ID:
            ${visit.visitorId}

            User Agent:
            ${visit.userAgent}

            Time:
            ${visit.timestamp}
            """.trimIndent()

        mailSender.send(message)
    }
}