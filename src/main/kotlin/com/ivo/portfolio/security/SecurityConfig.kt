package com.ivo.portfolio.security

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.security.config.annotation.web.builders.HttpSecurity
import org.springframework.security.core.userdetails.User
import org.springframework.security.core.userdetails.UserDetailsService
import org.springframework.security.provisioning.InMemoryUserDetailsManager
import org.springframework.security.web.SecurityFilterChain

@Configuration
class SecurityConfig {

    @Bean
    fun securityFilterChain(http: HttpSecurity): SecurityFilterChain {

        http
            .csrf { it.disable() }
            .authorizeHttpRequests {

                it.requestMatchers(
                    "/api/admin/stats",
                    "/api/admin/visits",
                    "/api/admin/**"
                ).hasRole("ADMIN")


                it.requestMatchers(
                    "/",
                    "/css/**",
                    "/js/**",
                    "/images/**",
                    "/favicon.ico",
                    "/api/**",
                    "/swagger-ui/**",
                    "/v3/api-docs/**",
                    "/actuator/**"
                ).permitAll()

                it.requestMatchers("/admin/**")
                    .hasRole("ADMIN")

                it.anyRequest()
                    .authenticated()
            }
            .httpBasic {}

        return http.build()
    }

    @Bean
    fun userDetailsService(): UserDetailsService {

        return InMemoryUserDetailsManager(
            User.withUsername("ivo")
                .password("{noop}SuperLongPasswordWithSpecialCharacters!@#")
                .roles("ADMIN")
                .build()
        )
    }
}