package com.lemonearthchoco.auditinglearn

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.data.jpa.repository.config.EnableJpaAuditing

@SpringBootApplication
@EnableJpaAuditing
class AuditingLearnApplication

fun main(args: Array<String>) {
    runApplication<AuditingLearnApplication>(*args)
}
