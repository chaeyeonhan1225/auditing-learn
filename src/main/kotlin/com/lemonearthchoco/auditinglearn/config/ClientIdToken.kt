package com.lemonearthchoco.auditinglearn.config

import org.springframework.security.authentication.AbstractAuthenticationToken
import org.springframework.security.core.GrantedAuthority

class ClientIdToken(
    private val clientId: String,
    authorities: Collection<GrantedAuthority> = emptyList()
): AbstractAuthenticationToken(authorities) {
    init {
        super.setAuthenticated(true)
    }


    override fun getCredentials(): Any? = null

    override fun getPrincipal(): Any = clientId
}
