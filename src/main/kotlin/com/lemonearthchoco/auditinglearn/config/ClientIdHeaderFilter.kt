package com.lemonearthchoco.auditinglearn.config

import jakarta.servlet.FilterChain
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.web.filter.OncePerRequestFilter

class ClientIdHeaderFilter(
    private val headerName: String = "x-client-id"
): OncePerRequestFilter() {
    override fun doFilterInternal(
        request: HttpServletRequest,
        response: HttpServletResponse,
        filterChain: FilterChain
    ) {
        val ctx = SecurityContextHolder.getContext()

        if (ctx.authentication == null) {
            val clientId = request.getHeader(headerName)
            if (clientId.isNullOrBlank()) {
                response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Unauthorized")
                return
            } else {
                ctx.apply {
                    authentication = ClientIdToken(clientId)
                }
            }
        }

        filterChain.doFilter(request, response)
    }
}