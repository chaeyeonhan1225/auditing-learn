package com.lemonearthchoco.auditinglearn.domain

import com.fasterxml.jackson.databind.ser.Serializers.Base
import jakarta.persistence.Id
import jakarta.persistence.Table
import jakarta.persistence.Entity
import jakarta.persistence.Column
import java.math.BigDecimal
import java.util.*

@Table(name = "product")
@Entity
data class Product(
    @Id
    val id: UUID = UUID.randomUUID(),
    @Column(nullable = false)
    val name: String,
    @Column(nullable = false)
    val currency: Currency,
    @Column(nullable = false)
    var price: BigDecimal,
): BaseEntity() {
    init {
        require(this.price > BigDecimal.ZERO) {
            "price must be positive."
        }
    }

    fun updatePrice(price: BigDecimal) {
        require(price > BigDecimal.ZERO) {
            "price must be positive"
        }
        this.price = price
    }
}
