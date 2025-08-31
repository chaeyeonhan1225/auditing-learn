package com.lemonearthchoco.auditinglearn.config

import org.springframework.boot.autoconfigure.security.servlet.PathRequest
import org.springframework.boot.autoconfigure.security.servlet.PathRequest.H2ConsoleRequestMatcher
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.core.annotation.Order
import org.springframework.security.config.annotation.web.builders.HttpSecurity
import org.springframework.security.config.http.SessionCreationPolicy
import org.springframework.security.web.SecurityFilterChain
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter


@Configuration
class SecurityConfig {
    @Bean
    fun clientIdHeaderFilter(): ClientIdHeaderFilter = ClientIdHeaderFilter()

    // 1) H2 콘솔 전용 체인 (우선순위 높게)
    @Bean
    @Order(1)
    fun h2ConsoleChain(http: HttpSecurity): SecurityFilterChain {
        http
            .securityMatcher(PathRequest.toH2Console())
            .csrf { it.disable() }
            .headers { headers ->
                headers.frameOptions { it.sameOrigin() } // H2 콘솔은 frame 사용
            }
            .authorizeHttpRequests { auth ->
                auth.anyRequest().permitAll()
            }
        return http.build()
    }

    // 2) 기본 체인 (나머지 경로)
    @Bean
    @Order(2)
    fun appChain(http: HttpSecurity): SecurityFilterChain {
        http
            .csrf { it.disable() }
            .sessionManagement { it.sessionCreationPolicy(SessionCreationPolicy.STATELESS) }
            .formLogin { it.disable() }
            .httpBasic { it.disable() }
            .logout { it.disable() }
            .authorizeHttpRequests {
                it.requestMatchers("/public/**").permitAll()
                it.anyRequest().authenticated()
            }
            .addFilterBefore(clientIdHeaderFilter(), UsernamePasswordAuthenticationFilter::class.java)
        return http.build()
    }
}