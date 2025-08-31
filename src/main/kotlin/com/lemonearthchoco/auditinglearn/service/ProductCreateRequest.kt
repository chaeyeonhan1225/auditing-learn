package com.lemonearthchoco.auditinglearn.service

import java.math.BigDecimal
import java.util.*

data class ProductCreateRequest(
    val name: String,
    val currency: String,
    val price: BigDecimal,
)
