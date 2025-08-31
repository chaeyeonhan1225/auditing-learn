package com.lemonearthchoco.auditinglearn.config

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.data.domain.AuditorAware
import org.springframework.security.core.context.SecurityContextHolder
import java.util.*

@Configuration
class AuditingConfig {
    @Bean
    fun auditorProvider(): AuditorAware<String> {
        return AuditorAware {
            val ctx = SecurityContextHolder.getContext()?.authentication
            println("principal = ${ctx?.principal}")
            Optional.ofNullable(ctx?.principal?.toString() ?: "test")
        }
    }
}